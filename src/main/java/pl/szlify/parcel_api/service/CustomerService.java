package pl.szlify.parcel_api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.szlify.parcel_api.mapper.CustomerMapper;
import pl.szlify.parcel_api.model.Customer;
import pl.szlify.parcel_api.model.command.CreateCustomerCommand;
import pl.szlify.parcel_api.model.dto.CustomerDto;
import pl.szlify.parcel_api.repository.CustomerRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Transactional
    public CustomerDto createCustomer(CreateCustomerCommand createCustomerCommand) {
        Customer customer = CustomerMapper.mapFromCommand(createCustomerCommand);
        Customer savedCustomer = customerRepository.save(customer);
        log.info("Created new customer: {} {}", savedCustomer.getFirstName(), savedCustomer.getLastName());

        return CustomerMapper.mapToDto(savedCustomer);
    }
}
