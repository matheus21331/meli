package com.mercadolivre.teste_tecnico.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mercadolivre.teste_tecnico.model.ProductModel;
import org.springframework.stereotype.Repository;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {

    private final String filePath = "classpath:products.json";

    public List<ProductModel> findAll() {
        try {
            File file = ResourceUtils.getFile(filePath);
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(file, new TypeReference<List<ProductModel>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Falha ao ler o arquivo de produtos.", e);
        }
    }

    public Optional<ProductModel> findById(String id) {
        return findAll().stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }
}