package com.examly.springapp.controller;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnService customerReturnService;

    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(@RequestBody CustomerReturn customerReturn) {
        CustomerReturn saved = customerReturnService.addCustomerReturn(customerReturn);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns() {
        List<CustomerReturn> returns = customerReturnService.getAllCustomerReturns();
        return new ResponseEntity<>(returns, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getCustomerReturnById(@PathVariable Long id) {
        CustomerReturn customerReturn = customerReturnService.getCustomerReturnById(id);
        return new ResponseEntity<>(customerReturn, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerReturn> updateCustomerReturn(@PathVariable Long id, @RequestBody CustomerReturn customerReturn) {
        CustomerReturn updated = customerReturnService.updateCustomerReturn(id, customerReturn);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerReturn(@PathVariable Long id) {
        customerReturnService.getCustomerReturnById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
