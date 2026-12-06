package com.example.firstjavacrudrest.controller;

import com.example.firstjavacrudrest.model.Customer;
import com.example.firstjavacrudrest.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CustomerController {

    private static final String STUDENT_ID = "73623";
    private static final String APPLICATION_NAME = "First Java CRUD REST API";
    private static final String VERSION = "0.0.1-SNAPSHOT";
    private static final String CONTRIBUTOR_STUDENT_ID = "73238";

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @GetMapping("/statistics")
    public java.util.Map<String, Object> statistics() {
        return java.util.Map.of(
                "totalCustomers", customerRepository.count(),
                "contributorStudentId", "73238");
    }
    // 1. Get all customers or filter by name (?name=John)
    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers(@RequestParam(required = false) String name) {
        List<Customer> customers;
        if (StringUtils.hasText(name)) {
            String searchTerm = name.trim();
            customers = customerRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(searchTerm, searchTerm);
        } else {
            customers = customerRepository.findAll();
        }
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    // 2. Get customer by ID
    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return customerRepository.findById(id)
                .map(customer -> new ResponseEntity<>(customer, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 3. Create a customer
    @PostMapping("/customers")
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
        if (customer.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        Customer savedCustomer = customerRepository.save(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    // 4. Update a customer
    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @Valid @RequestBody Customer customerDetails) {
        return customerRepository.findById(id)
                .map(customer -> {
                    customer.setFirstName(customerDetails.getFirstName());
                    customer.setLastName(customerDetails.getLastName());
                    customer.setEmail(customerDetails.getEmail());
                    Customer updatedCustomer = customerRepository.save(customer);
                    return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 5. Delete a customer
    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 6. Application Info Endpoint
    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> getAppInfo() {
        Map<String, String> info = Map.of(
                "studentId", STUDENT_ID,
                "applicationName", APPLICATION_NAME,
                "version", VERSION
        );
        return new ResponseEntity<>(info, HttpStatus.OK);
    }

    // 7. Statistics Endpoint Partner
    @GetMapping("/customers/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = Map.of(
                "totalCustomers", customerRepository.count(),
                "contributorStudentId", CONTRIBUTOR_STUDENT_ID
        );
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }
}
