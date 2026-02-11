package com.example.order_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateOrderRequest {

    @NotBlank(message = "Customer name can not be empty")
    private String customerName;

    @NotNull(message = "Amount is mandatory")
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    public CreateOrderRequest() {}

    public CreateOrderRequest(String customerName, Double amount) {
        this.customerName = customerName;
        this.amount = amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}