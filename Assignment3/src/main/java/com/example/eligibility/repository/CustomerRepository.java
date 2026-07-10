package com.example.eligibility.repository;

import com.example.eligibility.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query(value = "SELECT * FROM customers WHERE external_id = ?1", nativeQuery = true)
    Customer findByExternalId(String externalId);
}
