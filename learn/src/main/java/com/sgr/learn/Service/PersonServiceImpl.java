package com.sgr.learn.Service;

import com.sgr.learn.Entity.Person;
import com.sgr.learn.Repositories.PersonRepository;
import com.sgr.learn.Requestmodel.AddPersonRequest;
import com.sgr.learn.Requestmodel.UpdatePersonRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.PersonMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public ApiResponse<Person> addPerson(AddPersonRequest request) {

        Optional<Person> emailoptional = personRepository.findByEmail(request.getEmail());
        if (!emailoptional.isEmpty()) {
            return ApiResponse.failure("Email is AlreadyUsed");
        }


        Optional<Person> numoptional = personRepository.findByPhoneNumber(request.getPhoneNumber());
        if (!numoptional.isEmpty()) {
            return ApiResponse.failure("PhoneNumber is AlreadyUsed");
        }


        Person person = PersonMapper.toEntity(request);
        personRepository.save(person);
        return ApiResponse.success(person, "Add successfully");
    }

    @Override
    public ApiResponse<Person> UpdatePerson(UpdatePersonRequest request) {

        Optional<Person> existing = personRepository.findById(request.getId());
        if (existing.isEmpty()) {
            return ApiResponse.failure("Person Not Found");
        }

        Person person = existing.get();

        if (person.getEmail() != request.getEmail()) {
            Optional<Person> optional = personRepository.findByEmail(request.getEmail());
            if (!optional.isEmpty()) {
                return ApiResponse.failure("Email is AlreadyUsed");
            }

        }

        if (person.getPhoneNumber() != request.getPhoneNumber()) {

            Optional<Person> numoptional = personRepository.findByPhoneNumber(request.getPhoneNumber());
            if (!numoptional.isEmpty()) {
                return ApiResponse.failure("PhoneNumber is AlreadyUsed");
            }

        }
        PersonMapper.UpdatePerson(person, request);
        personRepository.save(person);
        return ApiResponse.success(person, "Update successfully");


    }

    @Override
    public ApiResponse<Person> getPersonById(Long id) {

        Optional<Person> optional = personRepository.findById(id);
        if (optional.isEmpty()) {
            return ApiResponse.failure("Person  Not Found" + id);
        }
        return ApiResponse.success(optional.get(), "Fetch  successfully");


    }

    @Override
    public ApiResponse<Person> deletePersonById(Long id) {

        Optional<Person>optional=personRepository.findById(id);
        if(optional.isEmpty()){
            return ApiResponse.failure("Person Not Found");
        }
        Person person=optional.get();
        personRepository.delete(person);
        return ApiResponse.success(null,"Delete successfully");
    }

    @Override
    public ApiResponse<List<Person>>getAllPerson() {
        List<Person> person=personRepository.findAll();
     return ApiResponse.success(person,"Success");
    }

}