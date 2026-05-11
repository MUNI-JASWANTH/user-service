package com.example.userservice.controller;

import com.example.userservice.dto.AddressRequest;
import com.example.userservice.model.Address;
import com.example.userservice.service.AddressService;
import org.springframework.web.bind.annotation.*;

import java.util.Iterator;
import java.util.List;

@RestController
@RequestMapping("/addresses")
public class AddressController {

    private final AddressService addressService;
    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping("/{userId}")
    public Address addAddress(@PathVariable Long userId,
                              @RequestBody AddressRequest request) {
        return addressService.addAddress(userId, request);
    }

    @GetMapping("/{userId}")
    public Iterable<Address> getUserAddresses(@PathVariable Long userId) {
        return addressService.getUserAddresses(userId);
    }

}
