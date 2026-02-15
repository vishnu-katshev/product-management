package com.product.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.product.model.Product;
import com.product.repository.ProductRepository;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // Show all products
    @GetMapping("/")
    public String viewHome(Model model) {
        model.addAttribute("list", repo.findAll());
        return "index";
    }

    // Show add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "form";
    }

    // Save product
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
        repo.save(product);
        return "redirect:/";
    }

    // Show update form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = repo.findById(id).orElse(null);
        model.addAttribute("product", product);
        return "form";
    }

    // Delete product
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
