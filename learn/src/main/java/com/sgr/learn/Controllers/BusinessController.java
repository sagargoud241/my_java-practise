package com.sgr.learn.Controllers;

import com.sgr.learn.Entity.Business;
import com.sgr.learn.Requestmodel.AddBusinessRequest;
import com.sgr.learn.Requestmodel.UpdateBookRequest;
import com.sgr.learn.Requestmodel.UpdateBusinessRequest;
import com.sgr.learn.Requestmodel.UpdateHouseRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.BusinessService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/business")
public class BusinessController {

    @Autowired
    private BusinessService businessService;

    @PostMapping
    public ResponseEntity<ApiResponse<Business>> AddBusiness(@Valid @RequestBody AddBusinessRequest request) {
        return ResponseEntity.ok(businessService.addBusiness(request));
    }


    @PutMapping()
    public ResponseEntity<ApiResponse<Business>> UpdateBusiness(@Valid @RequestBody UpdateBusinessRequest request) {
        return ResponseEntity.ok(businessService.updateBusiness(request));

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Business>> getBusinessById(@PathVariable Long id) {
        return ResponseEntity.ok(businessService.getBusinessById(id));
    }


   @DeleteMapping("/{id}")
   public ResponseEntity<ApiResponse<Business>> deleteBusinessById(@PathVariable Long id) {
       return ResponseEntity.ok(businessService.deleteBusinessById(id));
    }


   @GetMapping()
    public ResponseEntity<ApiResponse<List<Business>>> getAllBusiness() {
        return ResponseEntity.ok(businessService.getAllBusiness());
   }


}