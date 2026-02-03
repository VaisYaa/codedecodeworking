package com.example.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItemsDto {

    private int foodItemId;
    private String itemName;
    private String itemDescription;
    private boolean isVeg;
    private Number price;
    // to choose food based on restaurant
    private Integer restaurantID;
    private Integer quantity;
}
