package com.rahul.carrental.repository;

import com.rahul.carrental.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface rentalRepository extends JpaRepository<Rental, Integer> {
}
