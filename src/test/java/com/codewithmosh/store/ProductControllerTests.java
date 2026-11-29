package com.codewithmosh.store;

import com.codewithmosh.store.controllers.ProductController;
import com.codewithmosh.store.entities.Product;
import com.codewithmosh.store.mappers.ProductMapper;
import com.codewithmosh.store.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;

import static org.mockito.MockMakers.PROXY;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProductControllerTests {
    @Test
    void putUpdatesProductIdentifiedByPath() throws Exception {
        var products = mock(ProductRepository.class, withSettings().mockMaker(PROXY));
        var product = new Product();
        product.setId(1L);
        when(products.findById(1L)).thenReturn(Optional.of(product));
        var controller = new ProductController(products, Mappers.getMapper(ProductMapper.class), null, null);

        MockMvcBuilders.standaloneSetup(controller).build()
                .perform(put("/products/1").contentType("application/json")
                        .content("{\"name\":\"Updated product\",\"price\":20}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated product"));
        verify(products).save(product);
    }
}
