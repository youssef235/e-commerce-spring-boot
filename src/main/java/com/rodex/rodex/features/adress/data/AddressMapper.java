package com.rodex.rodex.features.adress.data;

import com.rodex.rodex.features.adress.domain.Address;
import com.rodex.rodex.features.auth.data.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {
    public AddressEntity toEntity(Address domain, UserEntity userEntity) {
        if (domain == null) return null;
        AddressEntity entity = new AddressEntity();
        entity.setId(domain.getId());
        entity.setAddressLine(domain.getAddressLine());
        entity.setCity(domain.getCity());
        entity.setLatitude(domain.getLatitude());
        entity.setLongitude(domain.getLongitude());
        entity.setDefault(domain.isDefault());
        entity.setUser(userEntity);
        return entity;
    }

    public Address toDomain(AddressEntity entity) {
        if (entity == null) return null;
        Address domain = new Address();
        domain.setId(entity.getId());
        domain.setAddressLine(entity.getAddressLine());
        domain.setCity(entity.getCity());
        domain.setLatitude(entity.getLatitude());
        domain.setLongitude(entity.getLongitude());
        domain.setDefault(entity.isDefault());
        domain.setUserId(entity.getUser().getId());
        return domain;
    }
}