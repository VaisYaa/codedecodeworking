package com.codedecode.foodcatalogue.dto;


import com.codedecode.foodcatalogue.entity.FoodItems;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodCataloguePage {

   private List<FoodItems> foodItemsList;
    private RestaurantDTO restaurantDTO;

}
