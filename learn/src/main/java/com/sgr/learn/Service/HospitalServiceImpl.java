package com.sgr.learn.Service;

import com.sgr.learn.Entity.Hospital;
import com.sgr.learn.Repositories.HospitalRepository;
import com.sgr.learn.Requestmodel.AddHospitalRequest;
import com.sgr.learn.Requestmodel.UpdateHospitalRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.HospitalMapper;
import com.sgr.learn.mapper.HouseMapper;
import org.aspectj.bridge.IMessage;
import org.aspectj.bridge.IMessageContext;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;

    public HospitalServiceImpl(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;

    }





    @Override
    public ApiResponse<Hospital> addHospital(AddHospitalRequest request) {

        Optional<Hospital> existing = hospitalRepository.findByEmail(request.getEmail());
        if (!existing.isEmpty()) {
            return ApiResponse.failure("Hospital already used");
        }

        Optional<Hospital> phoneNumberExists = hospitalRepository.findByPhoneNumber(request.getPhoneNumber());
        if (!phoneNumberExists.isEmpty()) {
            return ApiResponse.failure("hospital Number already used");
        }

        Hospital hospital = HospitalMapper.toEntity(request);
        hospitalRepository.save(hospital);
        return ApiResponse.success(hospital, "Added successfully");
    }





    @Override
    public ApiResponse<Hospital> updateHospital(UpdateHospitalRequest request) {
        Optional<Hospital> existing = hospitalRepository.findById(request.getId());
        if (existing.isEmpty()) {
            return ApiResponse.failure("Hospital not found");
        }


        Hospital hospital = existing.get();

        if (hospital.getEmail() != request.getEmail()) {
            Optional<Hospital> existingEmailId = hospitalRepository.findByEmail(request.getEmail());
            if (!existingEmailId.isEmpty()) {
                return ApiResponse.failure("Hospital already used");
            }
        }

        if (hospital.getPhoneNumber() != request.getPhoneNumber()) {
            Optional<Hospital> phoneNumberExists = hospitalRepository.findByPhoneNumber(request.getPhoneNumber());
            if (!phoneNumberExists.isEmpty()) {
                return ApiResponse.failure("hospital Number already used");
            }
        }

        HospitalMapper.UpdateHospital(hospital, request);
        hospitalRepository.save(hospital);
        return ApiResponse.success(hospital, "Update successfully");

    }




    @Override
    public ApiResponse<Hospital> getHospitalById(Long id) {
        Optional<Hospital> optional = hospitalRepository.findById(id);
        if (optional.isEmpty()) {
            return ApiResponse.failure("Hospital not found with ID" + id);
        }
            Hospital hospital = optional.get();
            return ApiResponse.success(hospital, "success");

    }



    @Override
    public ApiResponse<Hospital> deleteHospitalById(Long id) {
        Optional<Hospital>optional= hospitalRepository.findById(id);
        if(optional.isEmpty()){
            return ApiResponse.failure("Hospital not found with Id"+ id);
        }
        Hospital hospital=optional.get();
        hospitalRepository.delete(hospital);
        return ApiResponse.success(null, "delete successfully");

    }


    @Override
    public ApiResponse<List<Hospital>> getAllHospital() {
        List<Hospital>hospital=hospitalRepository.findAll();
        return ApiResponse.success(hospital, "success");
    }


}












//    @Override
//    public ApiResponse<Hospital> getHospitalById(Long id) {
//        Optional<Hospital>optional=hospitalRepository.findById(id);
//        if( optional.isEmpty()){
//            return ApiResponse.failure("Hospital is not found by Id"+id);
//        }
//        Hospital hospital = optional.get();
//        hospitalRepository.delete(hospital);
//        return ApiResponse.success(null, "deleted success");
//
//    }

