package com.fab_hotel_booking.repository;

import com.fab_hotel_booking.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {

    Optional<Address> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
