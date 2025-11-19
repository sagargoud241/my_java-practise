package com.sgr.learn.Controllers;

import com.sgr.learn.Entity.Person;
import com.sgr.learn.Requestmodel.AddPersonRequest;
import com.sgr.learn.Requestmodel.UpdatePersonRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.PersonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/person")
public class PersonController {

    @Autowired
    private  PersonService personService;

    @PostMapping
    public ResponseEntity<ApiResponse<Person>>addPerson(@Valid @RequestBody AddPersonRequest request){
        return ResponseEntity.ok(personService.addPerson(request));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<Person>>updatePerson(@Valid @RequestBody UpdatePersonRequest request){
        return ResponseEntity.ok(personService.UpdatePerson(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Person>>getPersonById(@PathVariable Long id){
        return ResponseEntity.ok(personService.getPersonById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Person>>deletePersonById(@PathVariable Long id){
        return ResponseEntity.ok(personService.deletePersonById(id));
    }
    @GetMapping()
    public ResponseEntity<ApiResponse<List<Person>>>getAllPerson(){
        return ResponseEntity.ok(personService.getAllPerson());
    }


}
