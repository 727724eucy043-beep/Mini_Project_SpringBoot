package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;
import com.examly.springapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepo purchaseOrderRepo;

    @Override
    public PurchaseOrder addPurchaseOrder(PurchaseOrder order) {
        return purchaseOrderRepo.save(order);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderRepo.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(Long id) {
        return purchaseOrderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PurchaseOrder not found with id: " + id));
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder order) {
        PurchaseOrder existing = purchaseOrderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PurchaseOrder not found with id: " + id));
        existing.setOrderNumber(order.getOrderNumber());
        existing.setOrderDate(order.getOrderDate());
        existing.setStatus(order.getStatus());
        existing.setSupplier(order.getSupplier());
        return purchaseOrderRepo.save(existing);
    }

    @Override
    public void deletePurchaseOrder(Long id) {
        purchaseOrderRepo.deleteById(id);
    }
}
