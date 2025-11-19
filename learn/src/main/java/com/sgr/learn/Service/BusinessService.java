package com.sgr.learn.Service;

import com.sgr.learn.Entity.Business;
import com.sgr.learn.Requestmodel.AddBusinessRequest;
import com.sgr.learn.Requestmodel.UpdateBusinessRequest;
import com.sgr.learn.Responsemodel.ApiResponse;

import java.util.List;

public interface BusinessService{

    ApiResponse<Business>addBusiness(AddBusinessRequest request);
    ApiResponse<Business>updateBusiness(UpdateBusinessRequest request);
    ApiResponse<Business>getBusinessById(Long id);
    ApiResponse<Business>deleteBusinessById(Long id);
    ApiResponse<List<Business>>getAllBusiness();
}
