package com.medicinesystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;

import com.medicinesystem.service.MedicineService;
import com.medicinesystem.model.Medicine;

@Controller
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    @Value("${low.stock.threshold:10}")
    private int lowStockThreshold;

    @GetMapping
    public String listMedicines(Model model) {
        System.out.println("GET /medicines - Showing medicines list");
        model.addAttribute("message", "Medicines list");
        model.addAttribute("medicines", medicineService.getAllMedicines());
        model.addAttribute("lowStockThreshold", lowStockThreshold);
        return "list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Medicine medicine = medicineService.getMedicineById(id).orElse(null);
        if (medicine == null) {
            model.addAttribute("error", "Medicine not found");
            return "redirect:/medicines";
        }
        model.addAttribute("medicine", medicine);
        return "add";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        System.out.println("GET /medicines/add - Showing add form");
        return "add";
    }

    @PostMapping("/add")
    public String addMedicine(
            @RequestParam String name,
            @RequestParam String manufacturer,
            @RequestParam String price,
            @RequestParam String quantity,
            @RequestParam String reorderLevel,
            @RequestParam String expiryDate,
            Model model) {

        System.out.println("=== FORM SUBMITTED ===");
        System.out.println("Name: " + name);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Expiry Date: " + expiryDate);

        // Build Medicine entity and save (create)
        try {
            Medicine m = new Medicine();
            m.setName(name);
            m.setManufacturer(manufacturer);
            m.setDescription("");
            m.setPrice(new BigDecimal(price));
            m.setQuantity(Integer.parseInt(quantity));
            m.setReorderLevel(Integer.parseInt(reorderLevel));
            m.setExpiryDate(LocalDate.parse(expiryDate));

            medicineService.saveMedicine(m);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to save medicine: " + e.getMessage());
            return "add";
        }

        return "redirect:/medicines";
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMedicine(@PathVariable Long id,
                                            MultiValueMap<String, String> form) {
        try {
            String name = form.getFirst("name");
            String manufacturer = form.getFirst("manufacturer");
            String price = form.getFirst("price");
            String quantity = form.getFirst("quantity");
            String reorderLevel = form.getFirst("reorderLevel");
            String expiryDate = form.getFirst("expiryDate");

            Medicine m = new Medicine();
            m.setName(name);
            m.setManufacturer(manufacturer);
            m.setDescription("");
            m.setPrice(new BigDecimal(price));
            m.setQuantity(Integer.parseInt(quantity));
            m.setReorderLevel(Integer.parseInt(reorderLevel));
            m.setExpiryDate(LocalDate.parse(expiryDate));

            Medicine updated = medicineService.updateMedicine(id, m);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMedicineApi(@PathVariable Long id) {
        try {
            medicineService.deleteMedicine(id);
            return ResponseEntity.ok("Deleted");
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @GetMapping("/low-stock")
    public String lowStockMedicines(Model model) {
        System.out.println("GET /medicines/low-stock - Showing low stock page");
        List<Medicine> low = medicineService.getLowStockMedicines(lowStockThreshold);
        model.addAttribute("medicines", low);
        model.addAttribute("info", low.isEmpty() ? "No low stock medicines found. All medicines are well stocked!" : "");
        model.addAttribute("lowStockThreshold", lowStockThreshold);
        return "low-stock";


    }
}