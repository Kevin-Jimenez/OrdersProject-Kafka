package com.ksjimen.order_consumer_service.service.impl;

import com.ksjimen.order_consumer_service.dto.OrderDTO;
import com.ksjimen.order_consumer_service.entity.OrderEntity;
import com.ksjimen.order_consumer_service.repository.OrderRepository;
import com.ksjimen.order_consumer_service.service.OrderConsumerService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class OrderConsumeServiceImpl implements OrderConsumerService {


    @Autowired
    private OrderRepository orderRepository;

    @Override
    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic = "create-order-topic", partitions = {"0"}),
            containerFactory = "kafkaListenerContainerFactory")
    public void consumeOrder(OrderDTO orderDTO) {
        OrderEntity order = OrderEntity.builder()
                .productName(orderDTO.getProductName())
                .productDescription(orderDTO.getProductDescription())
                .quantity(orderDTO.getQuantity())
                .price(orderDTO.getPrice())
                .build();

        OrderEntity orderSaved = orderRepository.save(order);
        System.out.println("Order saved: "+orderSaved.getOrderId());
    }
}
