package com.codedecode.foodcatalogue.controller;

import com.codedecode.foodcatalogue.dto.FoodCataloguePage;
import com.codedecode.foodcatalogue.dto.FoodItemsDTO;
import com.codedecode.foodcatalogue.entity.FoodItems;
import com.codedecode.foodcatalogue.service.FoodCatalogueService;
import jakarta.ws.rs.Path;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/foodCatalogue")
public class FoodCatalogueController {

    @Autowired
    FoodCatalogueService foodCatalogueService;

    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItemsDTO> addFoodItem(@RequestBody FoodItemsDTO foodItemsDTO)
    {
        FoodItemsDTO foodItemsAdded=foodCatalogueService.addFoodItem(foodItemsDTO);
        return new ResponseEntity<>(foodItemsAdded, HttpStatus.CREATED);

    }


    @GetMapping("/fetchRestaurantFoodItemisedById/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> fetchRestaurantWithFoodMenu(@PathVariable Integer restaurantId)
    {
        FoodCataloguePage foodCataloguePage=foodCatalogueService.fetchFoodcataloguePageDetails(restaurantId);
        return new ResponseEntity<>(foodCataloguePage, HttpStatus.OK);

    }
}


