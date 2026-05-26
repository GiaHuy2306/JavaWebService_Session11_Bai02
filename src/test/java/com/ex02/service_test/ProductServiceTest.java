package com.ex02.service_test;

import com.ex02.ProductService;
import com.ex02.ProductService.Product;
import com.ex02.ProductService.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product("P01", 100);
    }

    // Happy Path - thêm stock
    @Test
    void shouldAddStockSuccessfully() {

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        when(productRepository.save(any(Product.class)))
                .thenReturn(product);

        int result = productService.updateStock("P01", 50);

        assertThat(result).isEqualTo(150);

        verify(productRepository).save(product);
    }

    // Happy Path - trừ stock
    @Test
    void shouldSubtractStockSuccessfully() {

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        when(productRepository.save(any(Product.class)))
                .thenReturn(product);

        int result = productService.updateStock("P01", -30);

        assertThat(result).isEqualTo(70);

        verify(productRepository).save(product);
    }

    // Unhappy Path - stock âm
    @Test
    void shouldThrowExceptionWhenStockNegative() {

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        assertThatThrownBy(() ->
                productService.updateStock("P01", -200))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Resulting stock would be negative");

        verify(productRepository, never()).save(any());
    }

    // Unhappy Path - không tìm thấy product
    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(productRepository.findById("P99"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                productService.updateStock("P99", 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product not found with ID: P99");

        verify(productRepository, never()).save(any());
    }

    // verify save được gọi
    @Test
    void shouldCallSaveAfterUpdatingStock() {

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        when(productRepository.save(any(Product.class)))
                .thenReturn(product);

        productService.updateStock("P01", 10);

        verify(productRepository, times(1))
                .save(product);
    }
}
