package com.codedecode.foodcatalogue.service;

import com.codedecode.foodcatalogue.dto.FoodCataloguePage;
import com.codedecode.foodcatalogue.dto.FoodItemsDTO;
import com.codedecode.foodcatalogue.dto.RestaurantDTO;
import com.codedecode.foodcatalogue.entity.FoodItems;
import com.codedecode.foodcatalogue.mapper.FoodItemMapper;
import com.codedecode.foodcatalogue.repo.FoodItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FoodCatalogueService {

    @Autowired
    private FoodItemRepo foodItemRepo;

    @Autowired
    RestTemplate restTemplate;

    public FoodItemsDTO addFoodItem(FoodItemsDTO foodItemsDTO) {
       FoodItems foodItems= foodItemRepo.save(FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemsDTO));
       return FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(foodItems);
    }

    public FoodCataloguePage fetchFoodcataloguePageDetails(Integer restaurantId) {
        // foodItemListby restaurantID

        List<FoodItems> foodItemsListByRestaurantId=fetchFoodItemsListByRestuarantId(restaurantId);

        // restaurantDetails by restaurantId
        RestaurantDTO restaurantDetailsByRestaurantId=fetchRestaurantDetailsfromResServiceBYRestaurantId(restaurantId);

        // createFoodCatalguePage with FoodItemsList+RestaurantDetails
        FoodCataloguePage foodCataloguePage=createFoodCataloguePage(foodItemsListByRestaurantId,restaurantDetailsByRestaurantId);
        return foodCataloguePage;
    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItems> foodItemsListByRestaurantId, RestaurantDTO restaurantDetailsByRestaurantId) {

        FoodCataloguePage foodCataloguePage=new FoodCataloguePage();
        foodCataloguePage.setFoodItemsList(foodItemsListByRestaurantId);
        foodCataloguePage.setRestaurantDTO(restaurantDetailsByRestaurantId);
        return foodCataloguePage;
    }

    private RestaurantDTO fetchRestaurantDetailsfromResServiceBYRestaurantId(Integer restaurantId) {
       RestaurantDTO restaurantDTO= restTemplate.getForObject("http://RESTAURANTLISTING/restaurant/fetchRestaurantById/"+restaurantId,RestaurantDTO.class);
        return restaurantDTO;

    }

    private List<FoodItems> fetchFoodItemsListByRestuarantId(Integer restaurantId) {

        List<FoodItems> foodItemsList= foodItemRepo.findByRestaurantID(restaurantId);
        return foodItemsList;

    }
}
