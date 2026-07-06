package com.medicinesystem.config;

import com.medicinesystem.model.Medicine;
import com.medicinesystem.model.User;
import com.medicinesystem.service.MedicineService;
import com.medicinesystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private MedicineService medicineService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Initializing Default Data ===");
        createDefaultUsers();
        createSampleMedicines();
        System.out.println("=== Data Initialization Complete ===");
    }

    private void createDefaultUsers() {
        // Create default admin user
        if (userService.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setEmail("admin@medsystem.com");
            admin.setFullName("System Administrator");
            admin.setRole(User.Role.ADMIN);
            userService.createUser(admin);
            System.out.println("✓ Default admin user created: admin/admin123");
        }

        // Create default pharmacist
        if (userService.findByUsername("pharmacist").isEmpty()) {
            User pharmacist = new User();
            pharmacist.setUsername("pharmacist");
            pharmacist.setPassword("pharma123");
            pharmacist.setEmail("pharmacist@medsystem.com");
            pharmacist.setFullName("John Pharmacist");
            pharmacist.setRole(User.Role.PHARMACIST);
            userService.createUser(pharmacist);
            System.out.println("✓ Default pharmacist created: pharmacist/pharma123");
        }

        // Create default delivery staff
        if (userService.findByUsername("delivery").isEmpty()) {
            User delivery = new User();
            delivery.setUsername("delivery");
            delivery.setPassword("delivery123");
            delivery.setEmail("delivery@medsystem.com");
            delivery.setFullName("Mike Delivery");
            delivery.setRole(User.Role.DELIVERY_STAFF);
            userService.createUser(delivery);
            System.out.println("✓ Default delivery staff created: delivery/delivery123");
        }

        // Create default customer
        if (userService.findByUsername("customer").isEmpty()) {
            User customer = new User();
            customer.setUsername("customer");
            customer.setPassword("customer123");
            customer.setEmail("customer@medsystem.com");
            customer.setFullName("Sarah Customer");
            customer.setRole(User.Role.CUSTOMER);
            userService.createUser(customer);
            System.out.println("✓ Default customer created: customer/customer123");
        }
    }

    private void createSampleMedicines() {
        if (medicineService.getAllMedicines().isEmpty()) {
            // Sample medicine 1
            Medicine medicine1 = new Medicine();
            medicine1.setName("Paracetamol 500mg");
            medicine1.setDescription("Pain relief and fever reducer");
            medicine1.setManufacturer("PharmaCorp");
            medicine1.setPrice(new BigDecimal("5.99"));
            medicine1.setQuantity(100);
            medicine1.setReorderLevel(20);
            medicine1.setExpiryDate(LocalDate.now().plusYears(2));
            medicine1.setBatchNumber("BATCH001");
            medicine1.setCategory("Pain Relief");
            medicine1.setPrescriptionRequired(false);
            medicineService.saveMedicine(medicine1);

            // Sample medicine 2
            Medicine medicine2 = new Medicine();
            medicine2.setName("Amoxicillin 250mg");
            medicine2.setDescription("Antibiotic for bacterial infections");
            medicine2.setManufacturer("MediLife");
            medicine2.setPrice(new BigDecimal("12.50"));
            medicine2.setQuantity(50);
            medicine2.setReorderLevel(15);
            medicine2.setExpiryDate(LocalDate.now().plusYears(1));
            medicine2.setBatchNumber("BATCH002");
            medicine2.setCategory("Antibiotic");
            medicine2.setPrescriptionRequired(true);
            medicineService.saveMedicine(medicine2);

            // Sample medicine 3 (low stock)
            Medicine medicine3 = new Medicine();
            medicine3.setName("Vitamin C 1000mg");
            medicine3.setDescription("Immune system support");
            medicine3.setManufacturer("HealthPlus");
            medicine3.setPrice(new BigDecimal("8.75"));
            medicine3.setQuantity(5);
            medicine3.setReorderLevel(10);
            medicine3.setExpiryDate(LocalDate.now().plusYears(3));
            medicine3.setBatchNumber("BATCH003");
            medicine3.setCategory("Vitamin");
            medicine3.setPrescriptionRequired(false);
            medicineService.saveMedicine(medicine3);

            System.out.println("✓ Sample medicines created");
        }
    }
}