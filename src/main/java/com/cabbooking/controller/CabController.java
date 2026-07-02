package com.cabbooking.controller;

import com.cabbooking.entity.Cab;
import com.cabbooking.service.CabService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cabs")
public class CabController {

    private final CabService cabService;

    public CabController(CabService cabService) {
        this.cabService = cabService;
    }

    @PostMapping
    public Cab addCab(@RequestBody Cab cab) {
        return cabService.addCab(cab);
    }

    @GetMapping
    public List<Cab> getAllCabs() {
        return cabService.getAllCabs();
    }

    @GetMapping("/{id}")
    public Cab getCab(@PathVariable Long id) {
        return cabService.getCabById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteCab(@PathVariable Long id) {

        cabService.deleteCab(id);

        return "Cab deleted successfully";
    }

}