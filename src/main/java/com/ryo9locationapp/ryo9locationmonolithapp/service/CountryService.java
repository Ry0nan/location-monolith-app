package com.ryo9locationapp.ryo9locationmonolithapp.service;

import com.ryo9locationapp.ryo9locationmonolithapp.model.Country;
import com.ryo9locationapp.ryo9locationmonolithapp.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CountryService implements ICountryService {

    @Autowired
    private CountryRepository countryRepository;

    @Override
    public List<Country> findAll() {
        return countryRepository.findAll();
    }

    @Override
    public Optional<Country> findById(long id) {
        return countryRepository.findById(id);
    }

    @Override
    public Country save(Country country) {
        return countryRepository.save(country);
    }

    @Override
    public void deleteById(long id) {
        countryRepository.deleteById(id);
    }
}