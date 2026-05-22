package com.shooping.service;

import com.shooping.model.CartItem;
import com.shooping.model.Product;
import com.shooping.model.User;
import com.shooping.repository.CartItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private static final Logger log = LoggerFactory.getLogger(CartService.class);

    private final CartItemRepository cartItemRepository;

    public CartService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    public List<CartItem> getCartItems(User user) {
        return cartItemRepository.findByUser(user);
    }

    @Transactional
    public void addToCart(User user, Product product, int quantity) {
        log.info("添加购物车: user={}, product={}, quantity={}", user.getUsername(), product.getName(), quantity);
        var existing = cartItemRepository.findByUserIdAndProductId(user.getId(), product.getId());
        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            CartItem item = new CartItem(user, product, quantity);
            cartItemRepository.save(item);
        }
    }

    @Transactional
    public void updateQuantity(Long itemId, int quantity) {
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("购物车项不存在"));
        if (quantity <= 0) {
            cartItemRepository.delete(item);
        } else {
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }
    }

    @Transactional
    public void removeItem(Long itemId) {
        cartItemRepository.deleteById(itemId);
    }

    @Transactional
    public void clearCart(User user) {
        log.info("清空购物车: user={}", user.getUsername());
        cartItemRepository.deleteByUser(user);
    }

    public int getCartCount(User user) {
        return cartItemRepository.findByUser(user).stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}
