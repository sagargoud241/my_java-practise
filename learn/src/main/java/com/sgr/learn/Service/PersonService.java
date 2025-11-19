package com.sgr.learn.Service;

import com.sgr.learn.Entity.Person;
import com.sgr.learn.Requestmodel.AddPersonRequest;
import com.sgr.learn.Requestmodel.UpdatePersonRequest;
import com.sgr.learn.Responsemodel.ApiResponse;

import java.util.List;

public interface PersonService {
    ApiResponse<Person>addPerson(AddPersonRequest request);
    ApiResponse<Person>UpdatePerson(UpdatePersonRequest request);
    ApiResponse<Person>getPersonById(Long id);
    ApiResponse<Person>deletePersonById(Long id);
    ApiResponse<List<Person>>getAllPerson();

}
