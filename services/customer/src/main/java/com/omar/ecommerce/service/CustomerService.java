package com.omar.ecommerce.service;

import com.omar.ecommerce.dto.CustomerRequest;
import com.omar.ecommerce.dto.CustomerResponse;
import com.omar.ecommerce.exception.CustomerNotFoundException;
import com.omar.ecommerce.mapper.CustomerMapper;
import com.omar.ecommerce.model.Customer;
import com.omar.ecommerce.repository.CustomerRepository;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerResponse createCustomer(@Valid CustomerRequest request) {
        Customer newCustomer = this.repository.save(mapper.toCustomer(request));
        return mapper.toResponse(newCustomer);
    }

    public CustomerResponse updateCustomer(CustomerRequest request) {
        Customer customer = this.repository.findById(request.id())
                .orElseThrow(() -> new CustomerNotFoundException(
                        String.format("Cannot update customer:: No customer found with the provided ID: %s",
                                request.id())
                ));
        if (StringUtils.isNotBlank(request.firstname())) {
            customer.setFirstname(request.firstname());
        }
        if (StringUtils.isNotBlank(request.email())) {
            customer.setEmail(request.email());
        }
        if (request.address() != null) {
            customer.setAddress(request.address());
        }
        Customer updatedCustomer = this.repository.save(customer);
        return mapper.toResponse(updatedCustomer);
    }

    public List<CustomerResponse> findAllCustomers() {
        return  this.repository.findAll()
                .stream()
                .map(this.mapper::toResponse)
                .collect(Collectors.toList());
    }

    public CustomerResponse findById(String id) {
        return this.repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new CustomerNotFoundException(String.format("No customer found with the provided ID: %s", id)));
    }

    public boolean existsById(String id) {
        return this.repository.findById(id)
                .isPresent();
    }

    public void deleteCustomer(String id) {
        this.repository.deleteById(id);
    }
}
