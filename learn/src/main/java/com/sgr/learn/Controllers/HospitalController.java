package com.sgr.learn.Controllers;

import com.sgr.learn.Entity.Hospital;
import com.sgr.learn.Requestmodel.AddHospitalRequest;
import com.sgr.learn.Requestmodel.UpdateHospitalRequest;
import com.sgr.learn.Requestmodel.UpdateHouseRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.HospitalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    @PostMapping

    public ResponseEntity<ApiResponse<Hospital>>AddHospital(@Valid @RequestBody AddHospitalRequest request){
        return ResponseEntity.ok(hospitalService.addHospital(request));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<Hospital>>UpdateHospital(@Valid @RequestBody UpdateHospitalRequest request){
        return ResponseEntity.ok(hospitalService.updateHospital(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Hospital>>AddHospitalById(@PathVariable Long id){
        return ResponseEntity.ok(hospitalService.getHospitalById(id));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Hospital>>deleteHospitalById(@PathVariable Long id){
        return ResponseEntity.ok(hospitalService.deleteHospitalById(id));
    }



    @GetMapping()
    public ResponseEntity<ApiResponse<List<Hospital>>>getAllHospital(){
        return ResponseEntity.ok(hospitalService.getAllHospital());
    }
}
