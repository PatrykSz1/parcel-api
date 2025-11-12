package pl.szlify.parcel_api.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import pl.szlify.parcel_api.model.Parcel;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ParcelRepository extends JpaRepository<Parcel, UUID>, JpaSpecificationExecutor<Parcel> {

    Optional<Parcel> findByTrackingNumber(UUID trackingNumber);

    List<Parcel> findAllByCustomer_Id(UUID customerId);

    List<Parcel> findAllByWeightGreaterThan(BigDecimal minWeight);

    @Lock(LockModeType.OPTIMISTIC)
    Optional<Parcel> findById(UUID id);
}
