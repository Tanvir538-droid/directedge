package com.directedge.directedge.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.directedge.directedge.exception.ProductNotFoundException;
import com.directedge.directedge.model.Product;
import com.directedge.directedge.repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void addStock_addsToExistingQuantity() {
        Product product = new Product();
        product.setId(1L);
        product.setQuantity(20);

        when(repository.findById(1L)).thenReturn(Optional.of(product));
        when(repository.save(any(Product.class))).thenAnswer(i -> i.getArgument(0));

        Product result = service.addStock(1L, 25);

        assertEquals(45, result.getQuantity());
    }

    @Test
    void addStock_throwsWhenProductMissing() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> service.addStock(999L, 5));
        verify(repository, never()).save(any());
    }
}