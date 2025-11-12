package pl.szlify.parcel_api.model.dto;

import lombok.*;
import pl.szlify.parcel_api.model.Customer;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ParcelDto {

    private UUID id;
    private UUID trackingNumber;
    private BigDecimal weight;
    private UUID customerId;
}
