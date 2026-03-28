package com.tradepulse.backend.repository;



import com.tradepulse.backend.entity.AmazonSale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AmazonSalesRepository extends JpaRepository<AmazonSale, Long> {
}