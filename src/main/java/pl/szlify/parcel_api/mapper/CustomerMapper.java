package pl.szlify.parcel_api.mapper;

import org.springframework.stereotype.Component;
import pl.szlify.parcel_api.model.Customer;
import pl.szlify.parcel_api.model.command.CreateCustomerCommand;
import pl.szlify.parcel_api.model.dto.CustomerDto;

@Component
public class CustomerMapper {

    public static Customer mapFromCommand(CreateCustomerCommand createCustomerCommand) {
        Customer customer = new Customer();
        customer.setFirstName(createCustomerCommand.getFirstName());
        customer.setLastName(createCustomerCommand.getLastName());
        customer.setEmail(createCustomerCommand.getEmail());
        return customer;
    }

    public static CustomerDto mapToDto(Customer customer) {
        CustomerDto customerDto = new CustomerDto();
        customerDto.setId(customer.getId());
        customerDto.setFirstName(customer.getFirstName());
        customerDto.setLastName(customer.getLastName());
        return customerDto;
    }
}
