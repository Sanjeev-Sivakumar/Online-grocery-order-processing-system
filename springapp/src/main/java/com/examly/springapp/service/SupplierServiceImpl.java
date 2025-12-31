package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;
import java.util.List;

@Service
public class SupplierServiceImpl implements SupplierService {
    
    @Autowired
    private SupplierRepo supplierRepo;
    
    @Override
    public Supplier saveSupplier(Supplier supplier) {
        return supplierRepo.save(supplier);
    }
    
    @Override
    public List<Supplier> getAllSuppliers() {
        return supplierRepo.findAll();
    }
    
    @Override
    public Supplier getSupplierById(Long id) {
        return supplierRepo.findById(id).orElse(null);
    }
    
    @Override
    public Supplier updateSupplier(Long id, Supplier supplier) {
        supplier.setSupplierId(id);
        return supplierRepo.save(supplier);
    }
    
    @Override
    public void deleteSupplier(Long id) {
        supplierRepo.deleteById(id);
    }
}
