package com.playground.springshoppingcartapi.domain.request;

import java.math.BigDecimal;

public record CreateProductRequest(String name, BigDecimal price, String description) {
}
