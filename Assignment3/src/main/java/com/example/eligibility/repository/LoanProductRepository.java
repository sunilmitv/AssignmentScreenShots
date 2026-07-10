package com.example.eligibility.repository;

import com.example.eligibility.model.LoanProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanProductRepository extends JpaRepository<LoanProduct, Long> {

    @Query(value = "SELECT * FROM loan_products WHERE code = ?1", nativeQuery = true)
    LoanProduct findByCode(String code);
}
