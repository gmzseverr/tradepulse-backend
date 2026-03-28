package com.tradepulse.backend.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "amazon_sales")
@Data
public class AmazonSale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id")
    private String orderId;

    @Column(name = "product_category")
    private String productCategory;

    @Column(name = "total_revenue")
    private Double totalRevenue;
}