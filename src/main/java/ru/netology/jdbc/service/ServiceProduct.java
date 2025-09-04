package ru.netology.jdbc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.jdbc.repository.RepositoryProduct;

import java.util.List;

@Service
public class ServiceProduct {
    @Autowired
    private  RepositoryProduct repositoryUser;

    public List<String> getProducts(String name) {
        return repositoryUser.getProductName(name);
    }
}
