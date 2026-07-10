package com.example.eligibility.controller;

import com.example.eligibility.service.CustomerDataService;
import com.example.eligibility.service.LoanProductDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/eligibility")
public class EligibilityController {

    @Autowired
    private CustomerDataService customerDataService;

    @Autowired
    private LoanProductDataService loanProductDataService;

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "eligibility-engine");
    }

    @GetMapping("/check")
    public String checkEligibility(@RequestParam String customerId, @RequestParam String productId) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID is required");
        }
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }
        var customer = customerDataService.fetchCustomer(customerId);
        var product = loanProductDataService.fetchProduct(productId);
        return customer != null && product != null ? "ELIGIBLE" : "NOT_ELIGIBLE";
    }
}
