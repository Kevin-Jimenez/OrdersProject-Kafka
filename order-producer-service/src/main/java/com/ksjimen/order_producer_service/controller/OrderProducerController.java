package com.ksjimen.order_producer_service.controller;

import com.ksjimen.order_producer_service.dto.OrderDTO;
import com.ksjimen.order_producer_service.dto.ResponseDTO;
import com.ksjimen.order_producer_service.service.OrderProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderProducerController {

    @Autowired
    private OrderProducerService orderProducerService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createOrder(@Valid @RequestBody OrderDTO orderDTO){
        ResponseDTO responseDTO = orderProducerService.sendOrder(orderDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
