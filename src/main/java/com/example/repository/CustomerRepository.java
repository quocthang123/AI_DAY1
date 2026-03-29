package com.example.repository;

import com.example.entity.Customer;
import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByUser(User user);

    Optional<Customer> findByCustomerIdAndUser(Long customerId, User user);

    List<Customer> findByStatus(String status);

    List<Customer> findByCity(String city);

    List<Customer> findByCountry(String country);
}
