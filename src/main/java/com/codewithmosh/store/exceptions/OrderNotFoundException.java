package com.codewithmosh.store.exceptions;

import com.codewithmosh.store.entities.Order;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException() {
        super("Order not found ");
    }
}
