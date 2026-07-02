package com.cabbooking.service;

import com.cabbooking.entity.Vendor;
import com.cabbooking.repository.VendorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendorService {

    private final VendorRepository vendorRepository;

    public VendorService(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }

    // Add Vendor
    public Vendor addVendor(Vendor vendor) {

        if (vendorRepository.findByEmail(vendor.getEmail()).isPresent()) {
            throw new RuntimeException("Vendor email already exists");
        }

        if (vendorRepository.findByLicenseNumber(vendor.getLicenseNumber()).isPresent()) {
            throw new RuntimeException("License already exists");
        }

        return vendorRepository.save(vendor);
    }

    // Get All Vendors
    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    // Get Vendor by ID
    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
    }

    // Delete Vendor
    public void deleteVendor(Long id) {
        vendorRepository.deleteById(id);
    }
}