package com.ryo9locationapp.ryo9locationmonolithapp.service;

import com.ryo9locationapp.ryo9locationmonolithapp.model.Country;
import java.util.List;
import java.util.Optional;

public interface ICountryService {

    List<Country> findAll();

    Optional<Country> findById(long id);

    Country save(Country country);

    void deleteById(long id);
}