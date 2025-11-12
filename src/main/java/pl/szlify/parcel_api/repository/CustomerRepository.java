package pl.szlify.parcel_api.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import pl.szlify.parcel_api.model.Customer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID>, JpaSpecificationExecutor<Customer> {

    Optional<Customer> findByEmailIgnoreCase(String email);

    @Lock(LockModeType.OPTIMISTIC)
    Optional<Customer> findById(UUID id);

    Page<UUID> findAllByCustomerId(Pageable pageable);

    List<Customer> getAllWithParcelsByIdIn(List<UUID> customerIds);

}
