package com.sgr.learn.mapper;
import com.sgr.learn.Entity.Book;
import com.sgr.learn.Entity.School;
import com.sgr.learn.Requestmodel.AddSchoolRequest;

import com.sgr.learn.Requestmodel.UpdateSchoolRequest;

public class SchoolMapper {
    public static School toEntity(AddSchoolRequest request) {
        return new School(
                request.getSchoolName(),
                request.getContactEmail(),
                request.getContactPhone(),
                request.getAddress(),
                request.getCity(),
                request.getCreatedBy()

        );
    }
        public static School UpdateSchool(School school,UpdateSchoolRequest request){
        school.setSchoolName (request.getSchoolName());
        school.setContactEmail(request.getContactEmail());
        school.setContactPhone(request.getContactPhone());
        school.setAddress(request.getAddress());
        school.setCity(request.getCity());
        school.setUpdateBy(request.getUpdateBy());
        return school;
        }
}
