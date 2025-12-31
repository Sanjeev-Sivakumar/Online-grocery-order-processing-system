package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;
import java.util.List;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {
    
    @Autowired
    private CustomerReturnRepo customerReturnRepo;
    
    @Override
    public CustomerReturn saveCustomerReturn(CustomerReturn customerReturn) {
        return customerReturnRepo.save(customerReturn);
    }
    
    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return customerReturnRepo.findAll();
    }
    
    @Override
    public CustomerReturn getCustomerReturnById(Long id) {
        return customerReturnRepo.findById(id).orElse(null);
    }
    
    @Override
    public CustomerReturn updateCustomerReturn(Long id, CustomerReturn customerReturn) {
        customerReturn.setCustomerReturnId(id);
        return customerReturnRepo.save(customerReturn);
    }
    
    @Override
    public void deleteCustomerReturn(Long id) {
        customerReturnRepo.deleteById(id);
    }
}
