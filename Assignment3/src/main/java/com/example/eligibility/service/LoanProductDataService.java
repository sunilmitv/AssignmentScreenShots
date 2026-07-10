package com.example.eligibility.service;

import com.example.eligibility.repository.LoanProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LoanProductDataService {

    @Autowired
    private LoanProductRepository loanProductRepository;

    @Autowired
    private RestTemplate restTemplate;

    public String fetchProduct(String productId) {
        String url = "https://loan-product-service.example.com/products/" + productId;
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (Exception ex) {
            // Mock fallback for demo/testing when external service is unavailable
            return "{\"id\":\"" + productId + "\",\"name\":\"Demo Loan Product\"}";
        }
    }

    private boolean validateProductId(String productId) {
        return productId != null && !productId.isBlank();
    }
}
