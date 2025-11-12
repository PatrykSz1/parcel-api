package pl.szlify.parcel_api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.szlify.parcel_api.mapper.ItemMapper;
import pl.szlify.parcel_api.model.Item;
import pl.szlify.parcel_api.model.Parcel;
import pl.szlify.parcel_api.model.command.CreateItemCommand;
import pl.szlify.parcel_api.model.dto.ItemDto;
import pl.szlify.parcel_api.repository.ItemRepository;
import pl.szlify.parcel_api.repository.ParcelRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemService {

    private final ItemRepository itemRepository;
    private final ParcelRepository parcelRepository;

    @Transactional
    public ItemDto addItemToParcel(CreateItemCommand createItemCommand, UUID parcelId) {
        Parcel parcel = parcelRepository.findById(parcelId)
                .orElseThrow(() -> new IllegalArgumentException("Parcel not found"));
        Item item = ItemMapper.mapFromCommand(createItemCommand, parcel);
        item.setParcel(parcel);
        log.info("Adding item to item service: {}", item);
        return ItemMapper.mapToDto(itemRepository.save(item));
    }
}
