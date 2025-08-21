package com.rahul.carrental.service;

import com.rahul.carrental.entity.Rental;
import com.rahul.carrental.repository.rentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RentalServiceImpl implements RentalService {

    @Autowired
    private rentalRepository rentalRepository;

    public RentalServiceImpl(rentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    @Override
    public Rental addRental(Rental rental) {
        return rentalRepository.save(rental);
    }

    @Override
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }
}
