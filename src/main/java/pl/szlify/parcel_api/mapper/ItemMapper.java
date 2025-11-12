package pl.szlify.parcel_api.mapper;

import org.springframework.stereotype.Component;
import pl.szlify.parcel_api.model.Item;
import pl.szlify.parcel_api.model.Parcel;
import pl.szlify.parcel_api.model.command.CreateItemCommand;
import pl.szlify.parcel_api.model.dto.ItemDto;

@Component
public class ItemMapper {

    public static Item mapFromCommand(CreateItemCommand createItemCommand, Parcel parcel) {
        Item item = new Item();
        item.setName(createItemCommand.getName());
        item.setParcel(parcel);
        return item;
    }

    public static ItemDto mapToDto(Item item) {
        ItemDto itemDto = new ItemDto();
        itemDto.setId(item.getId());
        itemDto.setName(item.getName());
        return itemDto;
    }
}
