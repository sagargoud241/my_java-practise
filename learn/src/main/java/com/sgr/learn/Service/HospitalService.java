package com.sgr.learn.Service;

import com.sgr.learn.Entity.Hospital;
import com.sgr.learn.Requestmodel.AddHospitalRequest;
import com.sgr.learn.Requestmodel.UpdateHospitalRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import org.springframework.stereotype.Service;

import java.util.List;


public interface HospitalService {
    ApiResponse<Hospital>addHospital(AddHospitalRequest request);
    ApiResponse<Hospital>updateHospital(UpdateHospitalRequest request);
    ApiResponse<Hospital>deleteHospitalById(Long id);
    ApiResponse<Hospital>getHospitalById(Long id);
   ApiResponse<List<Hospital>>getAllHospital();
}
