package pl.szlify.parcel_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.szlify.parcel_api.mapper.ParcelMapper;
import pl.szlify.parcel_api.model.Customer;
import pl.szlify.parcel_api.model.Parcel;
import pl.szlify.parcel_api.model.command.CreateParcelCommand;
import pl.szlify.parcel_api.model.dto.ParcelDto;
import pl.szlify.parcel_api.repository.CustomerRepository;
import pl.szlify.parcel_api.repository.ParcelRepository;

@Service
@RequiredArgsConstructor
public class ParcelService {
    private final ParcelRepository parcelRepository;
    private final CustomerRepository customerRepository;

    @Transactional
    public ParcelDto registerParcel(CreateParcelCommand createParcelCommand) {
        Customer owner = customerRepository.findById(createParcelCommand.getCustomerId())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found for ID: " + createParcelCommand.getCustomerId()));

        Parcel parcel = ParcelMapper.mapFromCommand(createParcelCommand, owner);
        Parcel savedParcel = parcelRepository.save(parcel);

        return ParcelMapper.mapToDto(savedParcel);
    }
}
