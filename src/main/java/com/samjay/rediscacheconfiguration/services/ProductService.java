package com.samjay.rediscacheconfiguration.services;

import com.samjay.rediscacheconfiguration.dtos.ProductDto;
import com.samjay.rediscacheconfiguration.entities.Product;
import com.samjay.rediscacheconfiguration.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @CachePut(value = "PRODUCT_CACHE", key = "#result.id()")
    public ProductDto createProduct(ProductDto productDto) {

        Product product = new Product();

        product.setName(productDto.name());

        product.setPrice(productDto.price());

        Product savedProduct = productRepository.save(product);

        return new ProductDto(savedProduct.getId(), savedProduct.getName(), savedProduct.getPrice());
    }

    @Cacheable(value = "PRODUCT_CACHE", key = "#productId")
    public ProductDto getProduct(Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Cannot find product with ID" + productId));

        return new ProductDto(product.getId(), product.getName(), product.getPrice());
    }

    @CachePut(value = "PRODUCT_CACHE", key = "#result.id()")
    public ProductDto updateProduct(ProductDto productDto) {

        Product product = productRepository.findById(productDto.id())
                .orElseThrow(() -> new RuntimeException("Cannot find product with ID" + productDto.id()));

        product.setName(productDto.name());

        product.setPrice(productDto.price());

        Product updatedProduct = productRepository.save(product);

        return new ProductDto(updatedProduct.getId(), updatedProduct.getName(), updatedProduct.getPrice());
    }

    @CacheEvict(value = "PRODUCT_CACHE", key = "#productId")
    public void deleteProduct(Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Cannot find product with ID" + productId));

        productRepository.delete(product);
    }
}
