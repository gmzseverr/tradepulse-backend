package com.tradepulse.backend.controller;

import com.tradepulse.backend.entity.AmazonSale;
import com.tradepulse.backend.repository.AmazonSalesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "*") // İleride React bağladığımızda hata almamak için şimdiden ekleyelim
public class SalesController {

    @Autowired
    private AmazonSalesRepository amazonSalesRepository;

    @GetMapping("/all")
    public List<AmazonSale> getAllSales() {
        return amazonSalesRepository.findAll();
    }
}