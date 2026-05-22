package com.shooping.service;

import com.shooping.model.Product;
import com.shooping.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Page<Product> findPage(int page, int size) {
        return productRepository.findAll(PageRequest.of(page, size));
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> search(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<Product> search(String keyword, String category) {
        if (category != null && !category.isEmpty()) {
            return productRepository.findByCategoryAndNameContainingIgnoreCase(category, keyword);
        }
        return search(keyword);
    }

    public Product save(Product product) {
        log.info("保存商品: id={}, name={}", product.getId(), product.getName());
        return productRepository.save(product);
    }

    public void delete(Long id) {
        log.info("删除商品: id={}", id);
        productRepository.deleteById(id);
    }

    public List<String> getAllCategories() {
        return productRepository.findAll().stream()
                .map(Product::getCategory)
                .distinct()
                .sorted()
                .toList();
    }
}
