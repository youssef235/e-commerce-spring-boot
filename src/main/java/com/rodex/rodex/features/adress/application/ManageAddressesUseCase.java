package com.rodex.rodex.features.adress.application;
import com.rodex.rodex.features.adress.domain.Address;
import com.rodex.rodex.features.adress.domain.AddressRepository;
import com.rodex.rodex.features.auth.domain.User;
import com.rodex.rodex.features.auth.domain.UserRepository; 
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManageAddressesUseCase {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public ManageAddressesUseCase(AddressRepository addressRepository, UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }


    public Address addAddress(Address address) {
        User user = getCurrentUser();
        
        address.setUserId(user.getId());


        if (addressRepository.findByUserId(user.getId()).isEmpty()) {
            address.setDefault(true);
        }

        return addressRepository.save(address);
    }


    public List<Address> getUserAddressesByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return addressRepository.findByUserId(user.getId());
    }


    public Address updateAddress(Long addressId, Address updatedData) {
        User user = getCurrentUser();
        
        return addressRepository.findById(addressId)
                .map(existingAddress -> {

                    if (!existingAddress.getUserId().equals(user.getId())) {
                        throw new RuntimeException("Unauthorized to update this address");
                    }
                    
                    existingAddress.setAddressLine(updatedData.getAddressLine());
                    existingAddress.setCity(updatedData.getCity());
                    existingAddress.setLatitude(updatedData.getLatitude());
                    existingAddress.setLongitude(updatedData.getLongitude());
                    existingAddress.setDefault(updatedData.isDefault());
                    
                    return addressRepository.save(existingAddress);
                })
                .orElseThrow(() -> new RuntimeException("Address not found"));
    }


    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found from token"));
    }
}