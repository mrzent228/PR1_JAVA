package com.example.order.model.exception;

public class InvalidProductTypeException extends RuntimeException {

    public InvalidProductTypeException(Class<?> expected, Class<?> actual) {
        super("Очікувався тип товару " + expected.getSimpleName()
                + ", але отримано " + actual.getSimpleName());
    }
}
