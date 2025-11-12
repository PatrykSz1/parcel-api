package pl.szlify.parcel_api.mapper;

import org.springframework.stereotype.Component;
import pl.szlify.parcel_api.model.Customer;
import pl.szlify.parcel_api.model.Item;
import pl.szlify.parcel_api.model.Parcel;
import pl.szlify.parcel_api.model.command.CreateItemCommand;
import pl.szlify.parcel_api.model.command.CreateParcelCommand;
import pl.szlify.parcel_api.model.dto.ParcelDto;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Component
public class ParcelMapper {

    public static Parcel mapFromCommand(CreateParcelCommand createParcelCommand, Customer ownerCustomer) {
        Parcel parcel = new Parcel();
        UUID trackingNumber = UUID.randomUUID();
        parcel.setTrackingNumber(UUID.randomUUID());
        parcel.setWeight(createParcelCommand.getWeight());
        parcel.setTrackingNumber(trackingNumber);
        parcel.setCustomer(ownerCustomer);

        Set<Item> items = new HashSet<>();
        for (CreateItemCommand createItemCommand : createParcelCommand.getItems()) {
            Item item = ItemMapper.mapFromCommand(createItemCommand, parcel);
            item.setParcel(parcel);
            items.add(item);
        }
        parcel.setItems(items);
        return parcel;
    }

    public static ParcelDto mapToDto(Parcel parcel) {
        ParcelDto parcelDto = new ParcelDto();
        parcelDto.setId(parcel.getId());
        parcelDto.setTrackingNumber(parcel.getTrackingNumber());
        parcelDto.setWeight(parcel.getWeight());
        parcelDto.setCustomerId(parcel.getCustomer() != null ? parcel.getCustomer().getId() : null);
        return parcelDto;
    }
}

