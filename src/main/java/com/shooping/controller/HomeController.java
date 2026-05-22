package com.shooping.controller;

import com.shooping.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("products", productService.findAll());
        model.addAttribute("categories", productService.getAllCategories());
        return "home";
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String keyword,
                         @RequestParam(required = false) String category,
                         Model model) {
        model.addAttribute("products", productService.search(keyword != null ? keyword : "", category));
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentCategory", category);
        model.addAttribute("categories", productService.getAllCategories());
        return "product-list";
    }
}
