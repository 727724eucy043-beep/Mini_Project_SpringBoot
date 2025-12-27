package com.examly.springapp.service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;
import com.examly.springapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    @Autowired
    private CustomerReturnRepo customerReturnRepo;

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn cr) {
        return customerReturnRepo.save(cr);
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return customerReturnRepo.findAll();
    }

    @Override
    public CustomerReturn getCustomerReturnById(Long id) {
        return customerReturnRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CustomerReturn not found with id: " + id));
    }

    @Override
    public CustomerReturn updateCustomerReturn(Long id, CustomerReturn cr) {
        CustomerReturn existing = customerReturnRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CustomerReturn not found with id: " + id));
        existing.setReturnDate(cr.getReturnDate());
        existing.setQuantity(cr.getQuantity());
        existing.setReason(cr.getReason());
        existing.setProduct(cr.getProduct());
        return customerReturnRepo.save(existing);
    }

    @Override
    public void deleteCustomerReturn(Long id) {
        customerReturnRepo.deleteById(id);
    }
}
