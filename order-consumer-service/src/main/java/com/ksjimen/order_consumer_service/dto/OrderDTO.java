package com.ksjimen.order_consumer_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Data
public class OrderDTO {
    private Long orderId;
    @NotBlank(message = "Product name is required")
    private String productName;
    private String productDescription;
    @Min(value = 1, message = "Quantity must be greater than 0")
    private Integer quantity;
    @Positive(message = "Price must be greater than 0")
    private Double price;
}

