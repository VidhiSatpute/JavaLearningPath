package com.example.demo.service;

import com.example.demo.domain.Customer;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @CacheEvict(value = "customers", key = "#result.id", condition = "#result != null")
    public Customer createCustomer(Customer customer) {
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new BadRequestException("Customer with email " +
                    customer.getEmail() + " already exists");
        }
        if (customerRepository.existsByDrivingLicenseNumber(customer.getDrivingLicenseNumber())) {
            throw new BadRequestException("Customer with driving license number " +
                    customer.getDrivingLicenseNumber() + " already exists");
        }
        Customer saved = customerRepository.save(customer);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "customers", key = "#id")
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {
        Customer existingCustomer = getCustomerById(id);

        if (!existingCustomer.getEmail().equals(customer.getEmail()) &&
                customerRepository.existsByEmail(customer.getEmail())) {
            throw new BadRequestException("Customer with email " +
                    customer.getEmail() + " already exists");
        }

        if (!existingCustomer.getDrivingLicenseNumber().equals(customer.getDrivingLicenseNumber()) &&
                customerRepository.existsByDrivingLicenseNumber(customer.getDrivingLicenseNumber())) {
            throw new BadRequestException("Customer with driving license number " +
                    customer.getDrivingLicenseNumber() + " already exists");
        }

        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setDrivingLicenseNumber(customer.getDrivingLicenseNumber());
        existingCustomer.setLicenseExpiryDate(customer.getLicenseExpiryDate());

        Customer updated = customerRepository.save(existingCustomer);
        return updated;
    }

    @Override
    public void deleteCustomer(Long id) {
        Customer customer = getCustomerById(id);
        customerRepository.delete(customer);
    }

    // Evict cache after deletion
    @CacheEvict(value = "customers", key = "#id")
    public void evictCustomerCache(Long id) {
        // This method is intentionally left blank. It triggers cache eviction.
    }
}