package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrderItem;
import java.util.List;

public interface PurchaseOrderItemService {
    PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item);
    List<PurchaseOrderItem> getAllPurchaseOrderItems();
    List<PurchaseOrderItem> getItemsByOrderId(Long orderId);
    PurchaseOrderItem getPurchaseOrderItemById(Long id);
    PurchaseOrderItem updatePurchaseOrderItem(Long id, PurchaseOrderItem item);
    void deletePurchaseOrderItem(Long id);
}
