package com.sgr.learn.mapper;
import com.sgr.learn.Entity.Person;
import com.sgr.learn.Requestmodel.AddPersonRequest;
import com.sgr.learn.Requestmodel.UpdatePersonRequest;

public class PersonMapper {
    public static Person toEntity(AddPersonRequest request) {
        return new Person(
                request.getAddress(),
                request.getCity(),
                request.getCreatedBy(),
                request.getEmail(),
                request.getFirstName(),
                request.getLastName(),
                request.getMiddleName(),
                request.getPhoneNumber()


        );
    }
    public static Person UpdatePerson( Person person , UpdatePersonRequest request){
        person.setFirstName( request.getFirstName());
        person.setMiddleName(request.getMiddleName());
        person.setLastName( request.getLastName());
        person.setCity(request.getCity());
        person.setAddress( request.getAddress());
        person.setPhoneNumber( request.getPhoneNumber());
        person.setEmail(  request.getEmail());
        person.setUpdateBy(request.getUpdateBy());
         return person;
    }
}