package com.example.service;

import com.example.dto.CustomerDTO;
import com.example.entity.Customer;
import com.example.entity.User;
import com.example.repository.CustomerRepository;
import com.example.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        log.info("Creating customer for user ID: {}", customerDTO.getUserId());

        User user = userRepository.findById(customerDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + customerDTO.getUserId()));

        Customer customer = Customer.builder()
                .user(user)
                .companyName(customerDTO.getCompanyName())
                .address(customerDTO.getAddress())
                .city(customerDTO.getCity())
                .state(customerDTO.getState())
                .postalCode(customerDTO.getPostalCode())
                .country(customerDTO.getCountry())
                .contactPerson(customerDTO.getContactPerson())
                .contactPhone(customerDTO.getContactPhone())
                .contactEmail(customerDTO.getContactEmail())
                .creditLimit(customerDTO.getCreditLimit())
                .paymentsBalance(customerDTO.getPaymentsBalance())
                .status("ACTIVE")
                .build();

        Customer savedCustomer = customerRepository.save(customer);
        log.info("Customer created successfully with ID: {}", savedCustomer.getCustomerId());

        return mapToDTO(savedCustomer);
    }

    public CustomerDTO getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerId));
        return mapToDTO(customer);
    }

    public List<CustomerDTO> getCustomersByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        return customerRepository.findByUser(user)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<CustomerDTO> getCustomersByStatus(String status) {
        return customerRepository.findByStatus(status)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<CustomerDTO> getCustomersByCity(String city) {
        return customerRepository.findByCity(city)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public CustomerDTO updateCustomer(Long customerId, CustomerDTO customerDTO) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerId));

        customer.setCompanyName(customerDTO.getCompanyName());
        customer.setAddress(customerDTO.getAddress());
        customer.setCity(customerDTO.getCity());
        customer.setState(customerDTO.getState());
        customer.setPostalCode(customerDTO.getPostalCode());
        customer.setCountry(customerDTO.getCountry());
        customer.setContactPerson(customerDTO.getContactPerson());
        customer.setContactPhone(customerDTO.getContactPhone());
        customer.setContactEmail(customerDTO.getContactEmail());
        customer.setCreditLimit(customerDTO.getCreditLimit());

        Customer updatedCustomer = customerRepository.save(customer);
        return mapToDTO(updatedCustomer);
    }

    public void deleteCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerId));
        customer.setStatus("INACTIVE");
        customerRepository.save(customer);
        log.info("Customer with ID: {} has been deactivated", customerId);
    }

    public CustomerDTO mapToDTO(Customer customer) {
        return CustomerDTO.builder()
                .customerId(customer.getCustomerId())
                .userId(customer.getUser().getUserId())
                .companyName(customer.getCompanyName())
                .address(customer.getAddress())
                .city(customer.getCity())
                .state(customer.getState())
                .postalCode(customer.getPostalCode())
                .country(customer.getCountry())
                .contactPerson(customer.getContactPerson())
                .contactPhone(customer.getContactPhone())
                .contactEmail(customer.getContactEmail())
                .creditLimit(customer.getCreditLimit())
                .paymentsBalance(customer.getPaymentsBalance())
                .status(customer.getStatus())
                .createdDate(customer.getCreatedDate())
                .updatedDate(customer.getUpdatedDate())
                .build();
    }
}
