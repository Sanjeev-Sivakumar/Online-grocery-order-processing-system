package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;
import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnService customerReturnService;

    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(@RequestBody CustomerReturn customerReturn) {
        CustomerReturn savedCustomerReturn = customerReturnService.saveCustomerReturn(customerReturn);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomerReturn);
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns() {
        List<CustomerReturn> customerReturns = customerReturnService.getAllCustomerReturns();
        if (customerReturns.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(customerReturns);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getCustomerReturnById(@PathVariable Long id) {
        CustomerReturn customerReturn = customerReturnService.getCustomerReturnById(id);
        if (customerReturn == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customerReturn);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerReturn> updateCustomerReturn(@PathVariable Long id, @RequestBody CustomerReturn customerReturn) {
        CustomerReturn updatedCustomerReturn = customerReturnService.updateCustomerReturn(id, customerReturn);
        return ResponseEntity.ok(updatedCustomerReturn);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerReturn(@PathVariable Long id) {
        customerReturnService.deleteCustomerReturn(id);
        return ResponseEntity.ok().build();
    }
}
