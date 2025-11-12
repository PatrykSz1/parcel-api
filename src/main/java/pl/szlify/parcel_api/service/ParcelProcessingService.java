package pl.szlify.parcel_api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.szlify.parcel_api.model.Customer;
import pl.szlify.parcel_api.model.Parcel;
import pl.szlify.parcel_api.repository.CustomerRepository;
import pl.szlify.parcel_api.repository.ParcelRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ParcelProcessingService {

    private final CustomerRepository customerRepository;
    private final ParcelRepository parcelRepository;
    private static final int PAGE_SIZE = 500;

    @Scheduled(cron = "${parcel.processing.cron}")
    @Transactional(readOnly = true)
    public void processPendingParcels() {
        int page = 0;
        Page<UUID> customerIdsPage;

        do {
            customerIdsPage = customerRepository.findAllByCustomerId(PageRequest.of(page, PAGE_SIZE));
            List<UUID> customerIds = customerIdsPage.getContent();

            List<Customer> customers = customerRepository.getAllWithParcelsByIdIn(customerIds,PAGE_SIZE);
            if (customerIds.isEmpty()) {
                log.info("No pending customers found on page {}", page);
                break;
            }

            for (UUID customerId : customerIds) {
                log.info("Proccesing parcels for customer: {}",
                        customer.getId());
            }

            page++;
        } while (customerIdsPage.hasNext());

        log.info("Parcel processing job completed, processed {} pages", page);
    }
}
