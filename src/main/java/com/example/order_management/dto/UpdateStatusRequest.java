package com.example.order_management.dto;

import com.example.order_management.entity.OrderStatus;

import jakarta.validation.constraints.NotNull;

public class UpdateStatusRequest {

    @NotNull(message = "Status is mandatory")
    private OrderStatus status;

    public UpdateStatusRequest() {}

    public UpdateStatusRequest(OrderStatus status) {
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}

