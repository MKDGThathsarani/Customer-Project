package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.CustomerDto;
import org.example.service.impl.CustomerServiceimpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor

public class CustomerController {

    final CustomerServiceimpl services;

    @GetMapping("/get-all")
    public List<CustomerDto> getAll(){
        return  services.getAll();
    }


    @PostMapping("/add-customer")
    public boolean addCustomer(@RequestBody CustomerDto customerDto){
        return services.addCustomer(customerDto);
    }

    @PutMapping("/update")
    public boolean updateCustomer(@RequestBody CustomerDto customerDto){
        return
    }
}
