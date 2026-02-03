package com.codedecode.restaurantlisting.controller;

import com.codedecode.restaurantlisting.dto.RestaurantDTO;
import com.codedecode.restaurantlisting.entity.Restaurant;
import com.codedecode.restaurantlisting.exception.RestaurantNotFoundException;
import com.codedecode.restaurantlisting.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurant")
@CrossOrigin
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @GetMapping("/fetchAllRestaurants")
    public ResponseEntity<List<RestaurantDTO>>findAllRestaurants()
    {
       List<RestaurantDTO> allRestaurants= restaurantService.findAllRestaurants();
        return new ResponseEntity<>(allRestaurants, HttpStatus.OK);

    }

    @PostMapping("/addRestaurant")
    public ResponseEntity<RestaurantDTO> addRestaurant(@RequestBody RestaurantDTO restaurantDTO)
    {
        RestaurantDTO addedRestaurantInDB= restaurantService.addRestaurantInDB(restaurantDTO);
        return new ResponseEntity<>(addedRestaurantInDB, HttpStatus.CREATED);

    }

    @GetMapping("/fetchRestaurantById/{id}")
    public ResponseEntity<RestaurantDTO> findByRestaurantID(@PathVariable Integer id)
    {
        RestaurantDTO chosenRestaurant= restaurantService.findByRestaurantID(id);

        if (chosenRestaurant != null) {
            return ResponseEntity.ok(chosenRestaurant);              // 200
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404
        }
    }

//    @GetMapping("/restaurants/{id}")
//    public Restaurant getRestaurant(@PathVariable Integer id) {
//        return restaurantService.findByID(id)
//                .orElseThrow(() -> new RestaurantNotFoundException(id));
//
//
//    }

}
