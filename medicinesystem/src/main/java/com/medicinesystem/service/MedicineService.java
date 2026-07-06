package com.medicinesystem.service;

import com.medicinesystem.model.Medicine;
import com.medicinesystem.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    public Optional<Medicine> getMedicineById(Long id) {
        return medicineRepository.findById(id);
    }

    public Medicine saveMedicine(Medicine medicine) {
        System.out.println("Saving medicine: " + medicine);
        Medicine saved = medicineRepository.save(medicine);
        System.out.println("Medicine saved with ID: " + saved.getId());
        return saved;
    }

    public Medicine updateMedicine(Long id, Medicine medicineDetails) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with id: " + id));

        medicine.setName(medicineDetails.getName());
        medicine.setDescription(medicineDetails.getDescription());
        medicine.setManufacturer(medicineDetails.getManufacturer());
        medicine.setPrice(medicineDetails.getPrice());
        medicine.setQuantity(medicineDetails.getQuantity());
        medicine.setReorderLevel(medicineDetails.getReorderLevel());
        medicine.setExpiryDate(medicineDetails.getExpiryDate());
        medicine.setBatchNumber(medicineDetails.getBatchNumber());
        medicine.setCategory(medicineDetails.getCategory());
        medicine.setPrescriptionRequired(medicineDetails.getPrescriptionRequired());

        return medicineRepository.save(medicine);
    }

    public void deleteMedicine(Long id) {
        if (medicineRepository.existsById(id)) {
            medicineRepository.deleteById(id);
        }
    }

    public List<Medicine> searchMedicines(String name) {
        if (name == null || name.trim().isEmpty()) {
            return medicineRepository.findAll();
        }
        return medicineRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Medicine> getLowStockMedicines() {
        // default behavior: use repository's reorderLevel-based logic
        return medicineRepository.findLowStockMedicines();
    }

    public List<Medicine> getLowStockMedicines(int threshold) {
        return medicineRepository.findByQuantityLessThanEqual(threshold);
    }
}