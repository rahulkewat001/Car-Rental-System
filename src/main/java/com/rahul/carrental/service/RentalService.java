package com.rahul.carrental.service;

import com.rahul.carrental.entity.Rental;

import java.util.List;

public interface RentalService {

    Rental addRental(Rental rental);
    List<Rental> getAllRentals();

}
