package com.example.eligibility.service;

import com.example.eligibility.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CustomerDataService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RestTemplate restTemplate;

    public String fetchCustomer(String customerId) {
        String url = "https://customer-service.example.com/customers/" + customerId;
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (Exception ex) {
            // Mock fallback for demo/testing when external service is unavailable
            return "{\"id\":\"" + customerId + "\",\"name\":\"Demo Customer\"}";
        }
    }

    private boolean validateCustomerId(String customerId) {
        return customerId != null && !customerId.isBlank();
    }
}
