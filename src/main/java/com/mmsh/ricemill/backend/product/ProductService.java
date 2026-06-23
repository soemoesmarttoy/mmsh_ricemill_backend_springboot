package com.mmsh.ricemill.backend.product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product){
        Optional<Product> existing = productRepository.findByNameAndCompanyId(product.getName(), product.getCompanyId());
        if(existing.isEmpty()){
            Product newProduct = productRepository.save(product);
            return newProduct;
        }else{
            return existing.get();
        }
    }

    public List<Product> getAllProducts(UUID companyId){
        return productRepository.findAllByCompanyId(companyId);
    }
}
