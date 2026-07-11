package com.inventory.system.controller;

import com.inventory.system.model.Product;
import com.inventory.system.repository.TransactionRepository;
import com.inventory.system.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private ProductService productService;

    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        model.addAttribute("lowStock", productService.getLowStockProducts());
        model.addAttribute("totalProducts", products.size());
        model.addAttribute("totalStock", products.stream().mapToInt(Product::getQuantity).sum());
        model.addAttribute("transactions", transactionRepository.findByOrderByTimestampDesc());
        return "dashboard";
    }

    @GetMapping("/search")
    public String search(@RequestParam String query, Model model) {
        model.addAttribute("products", productService.searchProducts(query));
        return "dashboard :: productList";
    }
}
