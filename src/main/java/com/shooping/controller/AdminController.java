package com.shooping.controller;

import com.shooping.model.Product;
import com.shooping.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductService productService;

    public AdminController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String list(Model model) {
        model.addAttribute("products", productService.findAll());
        return "admin/product-list";
    }

    @GetMapping("/products/new")
    public String newForm(Model model) {
        model.addAttribute("product", new Product());
        return "admin/product-form";
    }

    @GetMapping("/products/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id)
                .orElseThrow(() -> new RuntimeException("商品不存在")));
        return "admin/product-form";
    }

    @PostMapping("/products/save")
    public String save(@ModelAttribute Product form, RedirectAttributes ra) {
        if (form.getId() != null) {
            Product existing = productService.findById(form.getId())
                    .orElseThrow(() -> new RuntimeException("商品不存在"));
            existing.setName(form.getName());
            existing.setDescription(form.getDescription());
            existing.setPrice(form.getPrice());
            existing.setStock(form.getStock());
            existing.setCategory(form.getCategory());
            existing.setImageUrl(form.getImageUrl());
            productService.save(existing);
        } else {
            productService.save(form);
        }
        ra.addFlashAttribute("message", "商品保存成功");
        return "redirect:/admin/products";
    }

    @GetMapping("/products/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        productService.delete(id);
        ra.addFlashAttribute("message", "商品已删除");
        return "redirect:/admin/products";
    }
}
