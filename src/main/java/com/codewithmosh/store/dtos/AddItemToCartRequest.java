package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Value;



/**
 * DTO for {@link com.codewithmosh.store.entities.Product}
 */
@Value
public class AddItemToCartRequest {
    @NotNull
    private Long productId;
}