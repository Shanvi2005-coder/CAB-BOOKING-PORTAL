package com.cabbooking.service;

import com.cabbooking.entity.Cab;
import com.cabbooking.repository.CabRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CabService {

    private final CabRepository cabRepository;

    public CabService(CabRepository cabRepository) {
        this.cabRepository = cabRepository;
    }

    public Cab addCab(Cab cab) {
        return cabRepository.save(cab);
    }

    public List<Cab> getAllCabs() {
        return cabRepository.findAll();
    }

    public Cab getCabById(Long id) {

        return cabRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Cab not found"));
    }

    public void deleteCab(Long id) {
        cabRepository.deleteById(id);
    }

}
