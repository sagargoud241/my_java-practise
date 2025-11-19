package com.sgr.learn.Controllers;

import com.sgr.learn.Entity.House;
import com.sgr.learn.Requestmodel.AddHouseRequest;
import com.sgr.learn.Requestmodel.UpdateHouseRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.HouseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/house")

public class HouseController {
@Autowired
    private HouseService houseService;

    @PostMapping
    public ResponseEntity<ApiResponse<House>>AddHouse(@Valid @RequestBody AddHouseRequest request){
   // return ResponseEntity.ok(houseService.addHouse(request));
    return ResponseEntity.ok(houseService.addHouse(request));
    }



    @PutMapping
    public ResponseEntity<ApiResponse<House>>UpdateHouse(@Valid  @RequestBody UpdateHouseRequest request){
        return ResponseEntity.ok(houseService.updateHouse(request));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<House>>getHouseById(@PathVariable Long id){
        return ResponseEntity.ok(houseService.getHouseById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<House>>deleteHouseById(@PathVariable Long id){
        return ResponseEntity.ok(houseService.deleteHouseById(id));
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<House>>>getAllHouse(){
        return ResponseEntity.ok(houseService.getAllHouse());
    }

}

