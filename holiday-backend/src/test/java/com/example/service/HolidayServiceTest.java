package com.example.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class HolidayServiceTest {

    @Autowired
    private HolidayService service;

    @Test
    void testSearchPackages() {
        // Add test data via repo, then assert service.searchPackages() returns expected
        // For brevity, just run it
        service.searchPackages(null);
    }
    // Add more tests for other methods
}