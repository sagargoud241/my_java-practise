package com.sgr.learn.Service;

import com.sgr.learn.Entity.House;
import com.sgr.learn.Requestmodel.AddHouseRequest;
import com.sgr.learn.Requestmodel.UpdateHouseRequest;
import com.sgr.learn.Responsemodel.ApiResponse;

import java.util.List;

public interface HouseService {

    ApiResponse<House>addHouse(AddHouseRequest request);
    ApiResponse<House>updateHouse(UpdateHouseRequest request);
    ApiResponse<House>getHouseById(Long id);
    ApiResponse<House>deleteHouseById(Long id);
    ApiResponse<List<House>>getAllHouse();

}
