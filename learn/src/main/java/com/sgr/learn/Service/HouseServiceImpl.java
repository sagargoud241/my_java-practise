package com.sgr.learn.Service;
import com.sgr.learn.Entity.Book;
import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Entity.House;
import com.sgr.learn.Repositories.HouseRepository;
import com.sgr.learn.Requestmodel.AddHouseRequest;
import com.sgr.learn.Requestmodel.UpdateEmployeeRequest;
import com.sgr.learn.Requestmodel.UpdateHouseRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.EmployeeMapper;
import com.sgr.learn.mapper.HouseMapper;
import jakarta.persistence.Id;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.events.Event;

import java.util.List;
import java.util.Optional;

@Service
public class HouseServiceImpl implements HouseService {

    private final HouseRepository houseRepository;

    public HouseServiceImpl(HouseRepository houseRepository) {
        this.houseRepository = houseRepository;
    }




    @Override
    public ApiResponse<House> addHouse(AddHouseRequest request) {

        Optional<House> existing = houseRepository.findByEmail(request.getEmail());
        if (!existing.isEmpty()) {
            return ApiResponse.failure("Email already used");
        }

        Optional<House> phoneNumberExists = houseRepository.findByPhoneNumber(request.getPhoneNumber());
        if (!phoneNumberExists.isEmpty()) {
            return ApiResponse.failure("Phone Number already used");
        }

       House house = HouseMapper.toEntity(request);
       houseRepository.save(house);
       return ApiResponse.success(house, "Added successfully");
    }

    @Override
    public ApiResponse<House> updateHouse(UpdateHouseRequest request) {


        Optional<House> existing = houseRepository.findById(request.getId());
        if (existing.isEmpty()) {
            return  ApiResponse.failure( "house not found");
            //  throw new IllegalArgumentException("Employee not found");
        }


        House house = existing.get();


        /// email id check
        if(house.getEmail()!=request.getEmail()){
            Optional<House> existingEmailId = houseRepository.findByEmail(request.getEmail());
            if (!existingEmailId.isEmpty()) {
                return ApiResponse.failure("Email already used");
            }
        }

        ///  phone number check
        if(house.getPhoneNumber()!=request.getPhoneNumber()){
            Optional<House> phoneNumberExists = houseRepository.findByPhoneNumber(request.getPhoneNumber());
            if (!phoneNumberExists.isEmpty()) {
                return ApiResponse.failure("Phone Number already used");
            }
        }

        HouseMapper.UpdateHouse(house, request);
        houseRepository.save(house);
        return  ApiResponse.success( house,"Updated successfully");

    }

    @Override
    public ApiResponse<House> getHouseById(Long id) {
        Optional<House> existing = houseRepository.findById(id);
        if (existing.isEmpty()) {
            return ApiResponse.failure("House not found");
        }
        return ApiResponse.success(existing.get(), "Fetch successfully");
    }


    @Override
    public ApiResponse<House> deleteHouseById(Long id) {
        Optional<House> existing =houseRepository.findById(id);
        if(existing.isEmpty()){
            return ApiResponse.failure("House is not found;"+  id);
        }
        House house = existing.get();
        houseRepository.delete(house);
        return  ApiResponse.success(null, "deleted success");
    }

    @Override
    public ApiResponse<List<House>> getAllHouse() {
        List<House> house = houseRepository.findAll();
        return ApiResponse.success(house, "success");
    }


}
