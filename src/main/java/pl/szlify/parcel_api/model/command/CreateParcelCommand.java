package pl.szlify.parcel_api.model.command;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateParcelCommand {

    @NotNull
    @DecimalMin("0.001")
    private BigDecimal weight;

    @NotNull
    private UUID customerId;

    @NotEmpty
    @Valid
    private List<CreateItemCommand> items;
}
