package ru.netology.jdbc.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class RepositoryProduct {
    @Autowired
    private NamedParameterJdbcTemplate template;
    private final String script;

    public RepositoryProduct() {
        this.script = read("select_product_name.sql");

    }

    private String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {
            return bufferedReader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения SQL скрипта из файла " + scriptFileName, e);
        }
    }

    public List<String> getProductName(String name) {
        try {
            List<String> result = template.queryForList(script, Map.of("name", name), String.class);
            return result;
        } catch (Exception e) {
            throw new RuntimeException("Ошибка выполнения SQL скрипта: " + script, e);
        }
    }
}
