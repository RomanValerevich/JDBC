package ru.netology.jdbc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.jdbc.service.ServiceProduct;

import java.util.List;

@RestController
public class ControllerProduct {
    @Autowired
    private  ServiceProduct serviceUser;


    @GetMapping("/products/fetch-product")
    public List<String> getProducts(@RequestParam String name) {
        return serviceUser.getProducts(name);
    }
}

