package com.sgr.learn.Service;

import com.sgr.learn.Entity.Book;
import com.sgr.learn.Entity.School;
import com.sgr.learn.Requestmodel.AddBookRequest;
import com.sgr.learn.Requestmodel.AddSchoolRequest;
import com.sgr.learn.Requestmodel.UpdateSchoolRequest;
import com.sgr.learn.Responsemodel.ApiResponse;

import java.util.List;

public interface SchoolService {


    ApiResponse<School> addSchool(AddSchoolRequest request);

    ApiResponse<School>updateSchool(UpdateSchoolRequest request);

    ApiResponse<School> getschoolById(Long id);


    ApiResponse<School> deleteSchoolById(Long id);

    ApiResponse<List<School>> getAllSchool();
}
