package com.nerchuko.restaurantlisting.mapper;

import com.nerchuko.restaurantlisting.dto.RestaurantDTO;
import com.nerchuko.restaurantlisting.entity.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RestaurantMapper {
    RestaurantMapper INSTANCE= Mappers.getMapper(RestaurantMapper.class);
    Restaurant mapRestaurantDtoToRestaurant(RestaurantDTO restaurantDTO);
    RestaurantDTO mapRestaurantToRestaurantDTO(Restaurant restaurant);

}
