package com.sgr.learn.mapper;

import com.sgr.learn.Entity.Business;
import com.sgr.learn.Requestmodel.AddBusinessRequest;
import com.sgr.learn.Requestmodel.UpdateBusinessRequest;

import javax.swing.text.html.parser.Entity;

public class BusinessMapper {
    public static Business toEntity(AddBusinessRequest request) {
        return new Business(
                request.getAddress(),
                request.getBusinessName(),
                request.getBusinessType(),
                request.getCreatedBy(),
                request.getEmail(),
                request.getIndustry(),
                request.getPhoneNumber()

        );
    }
    public static Business UpdateBusiness(Business business, UpdateBusinessRequest request){
        business.setBusinessName( request.getBusinessName());
        business.setBusinessType(request.getBusinessType());
        business.setAddress( request.getAddress());
        business.setIndustry(  request.getIndustry());
        business.setEmail( request.getEmail());
        business.setPhoneNumber(request.getPhoneNumber());
        business.setUpdateBy(  request.getUpdatedBy());
        return business;
    }

}
