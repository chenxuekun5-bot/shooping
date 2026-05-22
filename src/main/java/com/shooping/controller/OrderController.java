package com.shooping.controller;

import com.shooping.model.User;
import com.shooping.service.CartService;
import com.shooping.service.OrderService;
import com.shooping.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;
    private final UserService userService;

    public OrderController(OrderService orderService, CartService cartService, UserService userService) {
        this.orderService = orderService;
        this.cartService = cartService;
        this.userService = userService;
    }

    @GetMapping
    public String list(Principal principal, Model model) {
        User user = userService.findByUsername(principal.getName());
        model.addAttribute("orders", orderService.getUserOrders(user));
        return "orders";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.findById(id));
        return "order-detail";
    }

    @GetMapping("/checkout")
    public String checkoutForm(Principal principal, Model model) {
        User user = userService.findByUsername(principal.getName());
        model.addAttribute("cartItems", cartService.getCartItems(user));
        model.addAttribute("user", user);
        return "checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(@RequestParam String receiverName,
                             @RequestParam String phone,
                             @RequestParam String address,
                             Principal principal,
                             RedirectAttributes ra) {
        try {
            User user = userService.findByUsername(principal.getName());
            var order = orderService.createOrder(user, receiverName, phone, address);
            ra.addFlashAttribute("message", "订单已提交！订单号: " + order.getId());
            return "redirect:/orders";
        } catch (RuntimeException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/cart";
        }
    }
}
