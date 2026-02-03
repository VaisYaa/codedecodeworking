package com.codedecode.foodcatalogue.dto;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItemsDTO {

    private int foodItemId;
    private String itemName;
    private String itemDescription;
    private boolean isVeg;
    private Number price;
// to choose food based on restaurant
    private Integer restaurantID;
    @Column(nullable = false,columnDefinition = "INT DEFAULT 0")
    private Integer quantity;
}
