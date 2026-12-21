package com.storewayz.store;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface StoreRepository extends JpaRepository<Store, UUID> {

    Optional<Store> findByCode(String code);   // SELECT * FROM stores WHERE code = ?

    boolean existsByPhone(String phone);       // SELECT EXISTS(... WHERE phone = ?)
}