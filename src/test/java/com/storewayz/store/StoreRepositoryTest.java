package com.storewayz.store;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional        // undo everything after the test, so the DB stays clean
class StoreRepositoryTest {

    @Autowired
    StoreRepository storeRepository;   // Spring hands us the worker

    @Test
    void newStoreGetsSwzCodeAndPendingStatus() {
        Store saved = storeRepository.saveAndFlush(
                new Store("Kiran Test Mart", "Kiran", "test@storewayz.com", "9876543210"));

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCode()).startsWith("SWZ-");     // the DB made the code
        assertThat(saved.getStatus()).isEqualTo("pending");

        assertThat(storeRepository.findByCode(saved.getCode())).isPresent();
        assertThat(storeRepository.existsByPhone("9876543210")).isTrue();
    }
}