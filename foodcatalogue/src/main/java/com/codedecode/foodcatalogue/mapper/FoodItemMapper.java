package com.codedecode.foodcatalogue.mapper;

import com.codedecode.foodcatalogue.dto.FoodItemsDTO;
import com.codedecode.foodcatalogue.entity.FoodItems;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FoodItemMapper {

    FoodItemMapper INSTANCE = Mappers.getMapper(FoodItemMapper.class);

    FoodItemsDTO mapFoodItemToFoodItemDTO(FoodItems foodItems);

    FoodItems mapFoodItemDTOToFoodItem(FoodItemsDTO foodItemsDTO);

}
