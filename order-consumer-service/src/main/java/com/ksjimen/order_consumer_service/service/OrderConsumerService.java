package com.ksjimen.order_consumer_service.service;

import com.ksjimen.order_consumer_service.dto.OrderDTO;

public interface OrderConsumerService {

    void consumeOrder(OrderDTO orderDTO);
}
