package pl.szlify.parcel_api.model.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class CustomerDto {

    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
}
