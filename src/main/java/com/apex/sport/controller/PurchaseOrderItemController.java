package com.apex.sport.controller;

import com.apex.sport.model.PurchaseOrderItem;
import com.apex.sport.repository.PurchaseOrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-order-items")
@CrossOrigin(origins = "http://localhost:5173")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemRepository purchaseOrderItemRepository;

    @GetMapping("/order/{id}")
    public List<PurchaseOrderItem> getItemsByOrder(@PathVariable Long id) {
        return purchaseOrderItemRepository.findByPurchaseOrderPurchaseOrderId(id);
    }

    @PostMapping
    public PurchaseOrderItem addItem(@RequestBody PurchaseOrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Purchase order item cannot be null");
        }
        return purchaseOrderItemRepository.save(item);
    }
}
