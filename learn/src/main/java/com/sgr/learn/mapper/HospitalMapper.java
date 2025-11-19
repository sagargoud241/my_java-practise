package com.sgr.learn.mapper;
import com.sgr.learn.Entity.Hospital;
import com.sgr.learn.Requestmodel.AddHospitalRequest;
import com.sgr.learn.Requestmodel.UpdateHospitalRequest;
public class HospitalMapper {
    public static Hospital toEntity(AddHospitalRequest request) {
        return new Hospital(
                request.getHospitalName(),
                request.getAddress(),
                request.getCity(),
                request.getPhoneNumber(),
                request.getEmail(),
                request.getCreatedBy()
           );
    }


    public static Hospital UpdateHospital(Hospital hospital, UpdateHospitalRequest request){
        hospital.setHospitalName( request.getHospitalName());
        hospital.setAddress     (request.getAddress());
        hospital.setCity        (request.getCity());
        hospital.setPhoneNumber(request.getPhoneNumber());
        hospital.setEmail     (request.getEmail());
        hospital.setUpdateBy(request.getUpdateBy());
        return hospital;

    }


}
