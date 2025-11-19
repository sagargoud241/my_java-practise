package com.sgr.learn.Service;


import com.sgr.learn.Entity.Book;
import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Entity.School;
import com.sgr.learn.Repositories.BookRepository;
import com.sgr.learn.Repositories.SchoolRepository;
import com.sgr.learn.Requestmodel.AddSchoolRequest;
import com.sgr.learn.Requestmodel.UpdateSchoolRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.BookMapper;
import com.sgr.learn.mapper.EmployeeMapper;
import com.sgr.learn.mapper.SchoolMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class SchoolServiceImpl implements SchoolService{


    private final SchoolRepository schoolRepository;

    public SchoolServiceImpl(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    @Override
    public ApiResponse<School> addSchool(AddSchoolRequest request) {

        School school = SchoolMapper.toEntity(request);
        schoolRepository.save(school);
        return ApiResponse.success(school, "Added successfully");
    }

    public ApiResponse<School> updateSchool(UpdateSchoolRequest request) {
        Optional<School> existing = schoolRepository.findById(request.getId());
        if (existing.isEmpty()) {
            return ApiResponse.failure("School not found");
        }
        School school= existing.get();
        school= SchoolMapper.UpdateSchool(school,request);
        schoolRepository.save(school);
        return ApiResponse.success(school, "Updated successfully");
    }






    @Override
    public ApiResponse<School> getschoolById(Long id) {
        Optional<School> existing = schoolRepository.findById(id);
        if (existing.isEmpty()) {
            return ApiResponse.failure("School not found");
        }
        return ApiResponse.success(existing.get(), "Fetch successfully");
    }





    @Override
    public ApiResponse<School> deleteSchoolById(Long id) {
        Optional<School> optional = schoolRepository.findById(id);
        if (optional.isEmpty()) {
            return ApiResponse.failure("school not found with ID: " + id);
        }
        School school = optional.get();
        schoolRepository.delete(school);
        return ApiResponse.success(null, "deleted success");
    }


    @Override
    public ApiResponse<List<School>> getAllSchool() {
        List<School> school = schoolRepository.findAll();
        return ApiResponse.success(school, "success");
    }


}
