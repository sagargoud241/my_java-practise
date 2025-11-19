package com.sgr.learn.Service;

import com.sgr.learn.Entity.Business;
import com.sgr.learn.Entity.House;
import com.sgr.learn.Repositories.BusinessRepository;
import com.sgr.learn.Requestmodel.AddBusinessRequest;
import com.sgr.learn.Requestmodel.UpdateBusinessRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.BusinessMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class BusinessServiceImpl implements BusinessService {

    private final BusinessRepository businessRepository;

    public BusinessServiceImpl(BusinessRepository businessRepository) {
        this.businessRepository = businessRepository;
    }


    @Override
    public ApiResponse<Business> addBusiness(AddBusinessRequest request) {

        Optional<Business> optional = businessRepository.findByEmail(request.getEmail());
        if (!optional.isEmpty()) {
            return ApiResponse.failure("Email alreadyUsed");
        }

        Optional<Business> numOption = businessRepository.findByPhoneNumber(request.getPhoneNumber());
        if (!numOption.isEmpty()) {
            return ApiResponse.failure("PhoneNumber is already Used");
        }

        Business business = BusinessMapper.toEntity(request);
        businessRepository.save(business);
        return ApiResponse.success(business, "Add successfully");

    }




    @Override
    public ApiResponse<Business> updateBusiness(UpdateBusinessRequest request) {
        Optional<Business> optional = businessRepository.findById(request.getId());
        if (optional.isEmpty()) {
            return ApiResponse.failure("Business not found");
        }

        Business business = optional.get();

        if (business.getEmail()!= request.getEmail()) {

            Optional<Business> emailoptional = businessRepository.findByEmail(request.getEmail());
            if (!emailoptional.isEmpty()) {
                return ApiResponse.failure("Email already Used");
            }

        }
            if (business.getPhoneNumber() != request.getPhoneNumber()) {
                Optional<Business> numOption = businessRepository.findByPhoneNumber(request.getPhoneNumber());
                if (!numOption.isEmpty()) {
                    return ApiResponse.failure("PhoneNumber is already Used");
                }

            }

            BusinessMapper.UpdateBusiness(business, request);
            businessRepository.save(business);
            return ApiResponse.success(business, "Update successfully");
          }


    @Override
    public ApiResponse<Business> getBusinessById(Long id) {
        Optional<Business>optional=businessRepository.findById(id);
        if(optional.isEmpty()){
            return ApiResponse.failure("Business not found");
        }
        return ApiResponse.success(optional.get(), "Fetch successfully");
    }



    @Override
    public ApiResponse<Business> deleteBusinessById(Long id) {
        Optional<Business> existing =businessRepository.findById(id);
        if(existing.isEmpty()){
            return ApiResponse.failure("Business is not found;"+  id);
        }
        Business business = existing.get();
        businessRepository.delete(business);
        return  ApiResponse.success(null, "deleted success");
    }


    @Override
    public ApiResponse<List<Business>> getAllBusiness() {
        List<Business> business = businessRepository.findAll();
        return ApiResponse.success(business, "success");
    }



}

