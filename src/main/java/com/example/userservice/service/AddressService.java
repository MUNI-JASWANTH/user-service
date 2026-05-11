package com.example.userservice.service;

import com.example.userservice.dto.AddressRequest;
import com.example.userservice.model.Address;
import com.example.userservice.model.User;
import com.example.userservice.repository.AddressRepository;
import com.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    private AddressRepository addressRepo;
    private UserRepository userRepo;

    public AddressService(AddressRepository addressRepo, UserRepository userRepo) {
        this.addressRepo = addressRepo;
        this.userRepo = userRepo;
    }

    public Address addAddress(Long userId, AddressRequest request) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address address = new Address();
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setZipCode(request.getZipCode());
        address.setCountry(request.getCountry());
        address.setType(request.getType());
        address.setUser(user);

        return addressRepo.save(address);
    }

    public List<Address> getUserAddresses(Long userId) {
        return addressRepo.findByUserId(userId);
    }
}
