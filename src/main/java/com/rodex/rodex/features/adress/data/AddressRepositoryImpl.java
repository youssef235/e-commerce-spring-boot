package com.rodex.rodex.features.adress.data;

import com.rodex.rodex.features.adress.domain.Address;
import com.rodex.rodex.features.adress.domain.AddressRepository;
import com.rodex.rodex.features.auth.data.UserEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class AddressRepositoryImpl implements AddressRepository {

    private final JpaAddressRepository jpaAddressRepository;
    private final AddressMapper addressMapper;

    @PersistenceContext
    private EntityManager entityManager;

    public AddressRepositoryImpl(JpaAddressRepository jpaAddressRepository, AddressMapper addressMapper) {
        this.jpaAddressRepository = jpaAddressRepository;
        this.addressMapper = addressMapper;
    }

    @Override
    @Transactional
    public Address save(Address address) {

        UserEntity userEntity = entityManager.getReference(UserEntity.class, address.getUserId());


        AddressEntity entity = addressMapper.toEntity(address, userEntity);


        AddressEntity savedEntity = jpaAddressRepository.save(entity);


        return addressMapper.toDomain(savedEntity);
    }

    @Override
    public List<Address> findByUserId(Long userId) {
        return jpaAddressRepository.findByUserId(userId)
                .stream()
                .map(addressMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Address> findById(Long id) {
        return jpaAddressRepository.findById(id)
                .map(addressMapper::toDomain);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        jpaAddressRepository.deleteById(id);
    }
}