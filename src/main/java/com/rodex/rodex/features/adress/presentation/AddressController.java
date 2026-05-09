package com.rodex.rodex.features.adress.presentation;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rodex.rodex.features.adress.application.ManageAddressesUseCase;
import com.rodex.rodex.features.adress.domain.Address;

@RestController
@RequestMapping("/api/v1/addresses")
public class AddressController {

    private final ManageAddressesUseCase manageAddressesUseCase;

    public AddressController(ManageAddressesUseCase manageAddressesUseCase) {
        this.manageAddressesUseCase = manageAddressesUseCase;
    }


    @PostMapping
    public ResponseEntity<Address> add(@RequestBody Address address) {
        return ResponseEntity.ok(manageAddressesUseCase.addAddress(address));
    }


    @GetMapping("/my-addresses")
    public ResponseEntity<List<Address>> getMyAddresses() {

        String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        return ResponseEntity.ok(manageAddressesUseCase.getUserAddressesByEmail(userEmail));
    }
}