package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
import com.examly.springapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    @Autowired
    private PurchaseOrderItemRepo purchaseOrderItemRepo;

    @Override
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item) {
        return purchaseOrderItemRepo.save(item);
    }

    @Override
    public List<PurchaseOrderItem> getAllPurchaseOrderItems() {
        return purchaseOrderItemRepo.findAll();
    }

    @Override
    public List<PurchaseOrderItem> getItemsByOrderId(Long orderId) {
        return purchaseOrderItemRepo.findByPurchaseOrderPurchaseOrderId(orderId);
    }

    @Override
    public PurchaseOrderItem getPurchaseOrderItemById(Long id) {
        return purchaseOrderItemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PurchaseOrderItem not found with id: " + id));
    }

    @Override
    public PurchaseOrderItem updatePurchaseOrderItem(Long id, PurchaseOrderItem item) {
        PurchaseOrderItem existing = purchaseOrderItemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PurchaseOrderItem not found with id: " + id));
        existing.setQuantity(item.getQuantity());
        existing.setUnitPrice(item.getUnitPrice());
        existing.setPurchaseOrder(item.getPurchaseOrder());
        existing.setProduct(item.getProduct());
        return purchaseOrderItemRepo.save(existing);
    }

    @Override
    public void deletePurchaseOrderItem(Long id) {
        purchaseOrderItemRepo.deleteById(id);
    }
}
