package com.example.order.service;

import com.example.order.dto.OrderDto;
import com.example.order.dto.OrderDtoFromFE;
import com.example.order.dto.UserDto;
import com.example.order.entity.Order;
import com.example.order.mapper.OrderMapper;
import com.example.order.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    OrderRepo orderRepo;

    @Autowired
    SequenceGenerator sequenceGenerator;

    @Autowired
    RestTemplate restTemplate;

    public OrderDto saveOrderInDb(OrderDtoFromFE orderDtoFromFE) {
        Integer orderID = sequenceGenerator.generateNextOrderId();
        // Get UserDetails
        UserDto userDetails = fetchUserDeatilsFromUserId(orderDtoFromFE.getUserId());
        // GetFoodItems

        // GetRestaurant Details

        Order orderToBeSaved = new Order(orderID, orderDtoFromFE.getFoodItemsDtoList(), orderDtoFromFE.getRestaurantDto(), userDetails);
        orderRepo.save(orderToBeSaved);
        return OrderMapper.INSTANCE.mapOrdertoOrderDto(orderToBeSaved);
    }

    private UserDto fetchUserDeatilsFromUserId(Integer userId) {
        UserDto userDto = restTemplate.getForObject("http://USERINFO/user/fetchUserById/" + userId, UserDto.class);
        return userDto;
    }
}

