package com.codedecode.foodcatalogue.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItems {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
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
