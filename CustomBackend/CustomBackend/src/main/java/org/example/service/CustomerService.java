package org.example.service;

import org.example.dto.CustomerDto;

import java.util.List;

public interface CustomerService {

    List<CustomerDto> getAll();

    boolean addCustomer(CustomerDto customerDto);
    boolean updateCustomer (CustomerDto customerDto);
    boolean deleteCustomer (Integer id);
    CustomerDto searchById (Integer id);
    List<CustomerDto> searchByName(String name);
}
