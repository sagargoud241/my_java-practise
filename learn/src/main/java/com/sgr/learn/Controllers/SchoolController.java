package com.sgr.learn.Controllers;
import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Entity.School;
import com.sgr.learn.Requestmodel.AddSchoolRequest;
import com.sgr.learn.Requestmodel.UpdateSchoolRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.SchoolService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school")

public class SchoolController {

    @Autowired
   private SchoolService schoolService;

    @PostMapping
    public ResponseEntity<ApiResponse<School>> AddSchool(@Valid @RequestBody AddSchoolRequest request){
        return ResponseEntity.ok(schoolService.addSchool(request));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<School>>UpdateSchool(@Valid @RequestBody UpdateSchoolRequest request){
        return ResponseEntity.ok(schoolService.updateSchool(request));
    }

    @GetMapping("/{Id}")
    public ResponseEntity<ApiResponse<School>>getSchoolById(@PathVariable Long Id){
        return ResponseEntity.ok(schoolService.getschoolById(Id));
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<ApiResponse<School>>deleteSchoolById(@PathVariable Long Id){
        return ResponseEntity.ok(schoolService.deleteSchoolById(Id));
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<School>>>getAllSchool(){
        return ResponseEntity.ok(schoolService.getAllSchool());
    }


}
