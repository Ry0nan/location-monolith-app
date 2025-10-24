package com.ryo9locationapp.ryo9locationmonolithapp.repository;

import com.ryo9locationapp.ryo9locationmonolithapp.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
}