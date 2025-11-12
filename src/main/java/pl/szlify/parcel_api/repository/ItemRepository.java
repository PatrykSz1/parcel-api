package pl.szlify.parcel_api.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import pl.szlify.parcel_api.model.Item;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ItemRepository  extends JpaRepository<Item, UUID>, JpaSpecificationExecutor<Item> {
    Optional<Item> findByNameIgnoreCase(String name);

    @Lock(LockModeType.OPTIMISTIC)
    Optional<Item> findById(UUID id);

    List<Item> findByParcelId(UUID parcelId);
}
