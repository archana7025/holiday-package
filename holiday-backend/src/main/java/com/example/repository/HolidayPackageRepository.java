package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.entity.HolidayPackage;

public interface HolidayPackageRepository extends JpaRepository<HolidayPackage, Long> {
}