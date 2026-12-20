package org.example.service.impl;

import org.example.dto.CustomerDto;
import org.example.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceimpl implements CustomerService {
    @Override
    public List<CustomerDto> getAll() {
        return List.of();
    }

    @Override
    public boolean addCustomer(CustomerDto customerDto) {
        return false;
    }

    @Override
    public boolean updateCustomer(Integer id) {
        return false;
    }

    @Override
    public boolean deleteCustomer(Integer id) {
        return false;
    }

    @Override
    public CustomerDto searchById(Integer id) {
        return null;
    }

    @Override
    public List<CustomerDto> searchByName(String name) {
        return List.of();
    }
}
