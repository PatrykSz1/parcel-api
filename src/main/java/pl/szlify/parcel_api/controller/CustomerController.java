package pl.szlify.parcel_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.szlify.parcel_api.model.command.CreateCustomerCommand;
import pl.szlify.parcel_api.model.dto.CustomerDto;
import pl.szlify.parcel_api.service.CustomerService;


@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerDto> createCustomer(@RequestBody CreateCustomerCommand createCustomerCommand) {
        return new ResponseEntity<>(customerService.createCustomer(createCustomerCommand), HttpStatus.CREATED);
    }
}
