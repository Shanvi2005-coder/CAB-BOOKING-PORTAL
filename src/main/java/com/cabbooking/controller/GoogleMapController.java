package com.cabbooking.controller;

import com.cabbooking.service.GoogleMapService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/maps")
public class GoogleMapController {

    private final GoogleMapService service;

    public GoogleMapController(GoogleMapService service) {
        this.service = service;
    }

    @GetMapping("/key")
    public String key() {
        return service.getApiKey();
    }
}