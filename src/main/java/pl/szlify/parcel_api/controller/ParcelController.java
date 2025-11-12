package pl.szlify.parcel_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.szlify.parcel_api.model.command.CreateParcelCommand;
import pl.szlify.parcel_api.model.dto.ParcelDto;
import pl.szlify.parcel_api.service.ParcelService;

@RestController
@RequestMapping("/api/v1/parcels")
@RequiredArgsConstructor
public class ParcelController {

    private final ParcelService parcelService;

    @PostMapping
    public ResponseEntity<ParcelDto> registerParcel(@RequestBody CreateParcelCommand createParcelCommand) {
        return new ResponseEntity<>(parcelService.registerParcel(createParcelCommand), HttpStatus.CREATED);
    }
}