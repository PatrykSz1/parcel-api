package pl.szlify.parcel_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.szlify.parcel_api.model.command.CreateItemCommand;
import pl.szlify.parcel_api.model.dto.ItemDto;
import pl.szlify.parcel_api.service.ItemService;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping("/{parcelId}")
    public ResponseEntity<ItemDto> addItemToParcel(@RequestBody CreateItemCommand createItemCommand,
                                                   @PathVariable UUID parcelId) {
        return new ResponseEntity<>(itemService.addItemToParcel(createItemCommand, parcelId), HttpStatus.CREATED);
    }
}
