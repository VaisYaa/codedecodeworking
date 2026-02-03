package com.codedecode.restaurantlisting.exception;

public class RestaurantNotFoundException extends RuntimeException {

    public RestaurantNotFoundException(Integer id) {
        super("Restaurant " + id + " not found");
    }
}
