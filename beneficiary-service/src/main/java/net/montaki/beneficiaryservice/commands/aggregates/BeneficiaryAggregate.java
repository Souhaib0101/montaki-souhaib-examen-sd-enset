package net.montaki.beneficiaryservice.commands.aggregates;

import net.montaki.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.montaki.beneficiaryservice.commands.exceptions.InvalidRibException;
import net.montaki.coreapi.enums.PersonType;
import net.montaki.coreapi.events.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        if (command.getLastName() == null
                || command.getLastName().isBlank()
                || command.getFirstName() == null
                || command.getFirstName().isBlank()
                || command.getPersonType() == null) {
            throw new IllegalArgumentException(
                    "Nom, prenom et type obligatoires"
            );
        }

        if (!isValidRib(command.getRib())) {
            throw new InvalidRibException(
                    "RIB invalide : 24 chiffres attendus"
            );
        }

        apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()
        ));
    }

    private boolean isValidRib(String rib) {
        return rib != null
                && rib.matches("[0-9]{24}")
                && !rib.matches("0{24}");
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.getId();
        this.firstName = event.getFirstName();
        this.lastName = event.getLastName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }
}
