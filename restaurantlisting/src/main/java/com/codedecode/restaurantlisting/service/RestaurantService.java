package com.codedecode.restaurantlisting.service;

import com.codedecode.restaurantlisting.dto.RestaurantDTO;
import com.codedecode.restaurantlisting.entity.Restaurant;
import com.codedecode.restaurantlisting.mapper.RestaurantMapper;
import com.codedecode.restaurantlisting.repo.RestaurantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepo restaurantRepo;

    public List<RestaurantDTO> findAllRestaurants() {

        List<Restaurant> restaurantList=restaurantRepo.findAll();
        List<RestaurantDTO> restaurantDTOList=restaurantList.stream().map(restaurant -> RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDTO(restaurant)).toList();

        return  restaurantDTOList;

    }

    public RestaurantDTO addRestaurantInDB(RestaurantDTO restaurantDTO) {

         Restaurant restaurant=restaurantRepo.save(RestaurantMapper.INSTANCE.mapRestaurantDTOtoRestaurant(restaurantDTO));
        return RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDTO(restaurant);

    }

    public RestaurantDTO findByRestaurantID(Integer id) {

        Optional<Restaurant> restaurant=restaurantRepo.findById(id);
        if(restaurant.isPresent())
        {
            RestaurantDTO restaurantDTO=RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDTO(restaurant.get());
            return restaurantDTO;
        }
        return  null;
    }

    public RestaurantDTO findByID(Integer id) {

        Optional<Restaurant> restaurant=restaurantRepo.findById(id);
        if(restaurant.isPresent())
        {
            RestaurantDTO restaurantDTO=RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDTO(restaurant.get());
            return restaurantDTO;
        }
        return  null;
    }
}
