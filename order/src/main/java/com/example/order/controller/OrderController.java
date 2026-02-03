package com.example.order.controller;

import com.example.order.dto.OrderDto;
import com.example.order.dto.OrderDtoFromFE;
import com.example.order.service.OrderService;
import com.netflix.discovery.converters.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<OrderDto> saveOrder(@RequestBody OrderDtoFromFE orderDtoFromFE)
    {
        OrderDto orderSavedInDB=orderService.saveOrderInDb(orderDtoFromFE);
        return new ResponseEntity<>(orderSavedInDB, HttpStatus.CREATED);
    }

}
