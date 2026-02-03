package com.example.order.entity;


import com.example.order.dto.FoodItemsDto;
import com.example.order.dto.RestaurantDto;
import com.example.order.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document("order")
public class Order {

    private Integer orderId;
    private List<FoodItemsDto> foodItemsDtoList;
    private RestaurantDto restaurantDto;
    private UserDto userDto;
}
