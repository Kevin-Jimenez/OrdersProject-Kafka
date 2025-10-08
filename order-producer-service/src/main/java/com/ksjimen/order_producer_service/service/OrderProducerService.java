package com.ksjimen.order_producer_service.service;

import com.ksjimen.order_producer_service.dto.OrderDTO;
import com.ksjimen.order_producer_service.dto.ResponseDTO;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@AllArgsConstructor
@RequiredArgsConstructor
@Service
public class OrderProducerService {

    @Value("spring.kafka.topic-name")
    private String topicName;

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public ResponseDTO sendOrder(OrderDTO orderDTO){
        kafkaTemplate.send("create-order-topic", orderDTO);

        return ResponseDTO.builder()
                .messageResponse("Send order successfully")
                .build();
    }
}
