package com.example.order.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDtoFromFE {

    private Integer userId;
    private List<FoodItemsDto> foodItemsDtoList;
    private RestaurantDto restaurantDto;

}
