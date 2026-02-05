package com.apex.sport.config;

import com.apex.sport.model.*;
import com.apex.sport.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(
            ProductRepository productRepository,
            CategoryRepository categoryRepository,
            SupplierRepository supplierRepository,
            PurchaseOrderRepository purchaseOrderRepository,
            UserRepository userRepository,
            FeedbackRepository feedbackRepository,
            ComplaintRepository complaintRepository,
            PurchaseOrderItemRepository purchaseOrderItemRepository,
            CustomerReturnRepository customerReturnRepository) {
        return args -> {
            // Clear existing data in correct order to respect constraints
            customerReturnRepository.deleteAll();
            feedbackRepository.deleteAll();
            complaintRepository.deleteAll();
            purchaseOrderItemRepository.deleteAll();
            purchaseOrderRepository.deleteAll();
            productRepository.deleteAll();
            categoryRepository.deleteAll();
            supplierRepository.deleteAll();
            userRepository.deleteAll();

            // 1. Create User
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@apexsport.com");
            userRepository.save(admin);

            // 2. Create Categories
            Category footwear = new Category();
            footwear.setCategoryName("Footwear");
            categoryRepository.save(footwear);

            Category apparel = new Category();
            apparel.setCategoryName("Apparel");
            categoryRepository.save(apparel);

            Category accessories = new Category();
            accessories.setCategoryName("Accessories");
            categoryRepository.save(accessories);

            // 3. Create Suppliers
            Supplier nitroFit = new Supplier();
            nitroFit.setSupplierName("NitroFit Supplies");
            nitroFit.setEmail("contact@nitrofit.com");
            supplierRepository.save(nitroFit);

            Supplier apexFabrics = new Supplier();
            apexFabrics.setSupplierName("Apex Fabrics Co.");
            apexFabrics.setEmail("info@apexfabrics.com");
            supplierRepository.save(apexFabrics);

            Supplier globalGear = new Supplier();
            globalGear.setSupplierName("Global Gear Ltd.");
            globalGear.setEmail("sales@globalgear.com");
            supplierRepository.save(globalGear);

            // 4. Create Products
            Product shoes = new Product();
            shoes.setProductName("Apex Velocity Shoes");
            shoes.setDescription("High-performance running shoes");
            shoes.setPrice(129.99);
            shoes.setStockQuantity(50);
            shoes.setImgUrl("/shoes.png");
            shoes.setCategory(footwear);
            productRepository.save(shoes);

            Product jacket = new Product();
            jacket.setProductName("Storm Performance Jacket");
            jacket.setDescription("Weather-resistant athletic jacket");
            jacket.setPrice(189.00);
            jacket.setStockQuantity(30);
            jacket.setImgUrl("/jacket.png");
            jacket.setCategory(apparel);
            productRepository.save(jacket);

            Product bag = new Product();
            bag.setProductName("Pro Athlete Duffel");
            bag.setDescription("Spacious gym bag with compartments");
            bag.setPrice(75.50);
            bag.setStockQuantity(100);
            bag.setImgUrl("/bag.png");
            bag.setCategory(accessories);
            productRepository.save(bag);

            Product watch = new Product();
            watch.setProductName("Titanium Smart Tracker");
            watch.setDescription("Next-gen fitness tracking watch");
            watch.setPrice(249.99);
            watch.setStockQuantity(25);
            watch.setImgUrl("/watch.png");
            watch.setCategory(accessories);
            productRepository.save(watch);

            // 5. Create Diverse Purchase Orders
            PurchaseOrder po1 = new PurchaseOrder();
            po1.setOrderNumber("ORD-2026-101");
            po1.setOrderDate(new Date(System.currentTimeMillis() - 86400000L * 5)); // 5 days ago
            po1.setStatus("Shipped");
            po1.setAmount(4200.00);
            po1.setSupplier(nitroFit);
            purchaseOrderRepository.save(po1);

            PurchaseOrder po2 = new PurchaseOrder();
            po2.setOrderNumber("ORD-2026-102");
            po2.setOrderDate(new Date(System.currentTimeMillis() - 86400000L * 3)); // 3 days ago
            po2.setStatus("Pending");
            po2.setAmount(1850.25);
            po2.setSupplier(apexFabrics);
            purchaseOrderRepository.save(po2);

            PurchaseOrder po3 = new PurchaseOrder();
            po3.setOrderNumber("ORD-2026-103");
            po3.setOrderDate(new Date(System.currentTimeMillis() - 86400000L * 1)); // 1 day ago
            po3.setStatus("Delivered");
            po3.setAmount(12400.00);
            po3.setSupplier(globalGear);
            purchaseOrderRepository.save(po3);

            // 6. Create Initial Feedback/Complaints
            Feedback f1 = new Feedback();
            f1.setProduct(shoes);
            f1.setUser(admin);
            f1.setRating(5);
            f1.setComment("Most comfortable shoes I have ever owned!");
            feedbackRepository.save(f1);

            Complaint c1 = new Complaint();
            c1.setProduct(jacket);
            c1.setUser(admin);
            c1.setIssueType("Size Issue");
            c1.setDescription("Large size feels more like a Medium.");
            complaintRepository.save(c1);
        };
    }
}
