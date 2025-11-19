package com.sgr.learn.mapper;

import com.sgr.learn.Entity.Hospital;
import com.sgr.learn.Entity.House;
import com.sgr.learn.Requestmodel.AddHouseRequest;
import com.sgr.learn.Requestmodel.UpdateHospitalRequest;
import com.sgr.learn.Requestmodel.UpdateHouseRequest;

public class HouseMapper {
    public static House toEntity(AddHouseRequest request){
        return new House(
                request.getHouseName(),
                request.getAddress(),
                request.getCountry(),
                request.getEmail(),
                request.getPhoneNumber(),
                request.getCreatedBy()
        );
    }

    public static House UpdateHouse(House house, UpdateHouseRequest request){
        house.setHouseName( request.getHouseName());
        house.setAddress( request.getAddress());
        house.setCountry( request.getCountry());
        house.setEmail( request.getEmail());
        house.setPhoneNumber( request.getPhoneNumber());
        house.setUpdateBy(  request.getUpdatedBy());
        return house;

    }


}
