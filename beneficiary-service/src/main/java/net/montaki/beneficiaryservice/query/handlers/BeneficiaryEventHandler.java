package net.montaki.beneficiaryservice.query.handlers;

import lombok.AllArgsConstructor;
import net.montaki.coreapi.events.BeneficiaryCreatedEvent;
import net.montaki.beneficiaryservice.query.entities.Beneficiary;
import net.montaki.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class BeneficiaryEventHandler {

    private BeneficiaryRepository repository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        Beneficiary beneficiary = Beneficiary.builder()
                .id(event.getId())
                .firstName(event.getFirstName())
                .lastName(event.getLastName())
                .rib(event.getRib())
                .personType(event.getPersonType())
                .build();

        repository.save(beneficiary);
    }
}
