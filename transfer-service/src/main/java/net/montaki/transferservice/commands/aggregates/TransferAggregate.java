package net.montaki.transferservice.commands.aggregates;

import net.montaki.coreapi.enums.TransferStatus;
import net.montaki.coreapi.events.TransferCreatedEvent;
import net.montaki.coreapi.events.TransferStatusChangedEvent;
import net.montaki.transferservice.commands.commands.ChangeTransferStatusCommand;
import net.montaki.transferservice.commands.commands.CreateTransferCommand;
import net.montaki.transferservice.commands.exceptions.InvalidTransferException;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.Instant;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class TransferAggregate {
    private static final BigDecimal MINIMUM_EXCLUSIVE = new BigDecimal("100");
    private static final BigDecimal SIMULATED_BALANCE = new BigDecimal("10000.00");

    @AggregateIdentifier
    private String id;
    private TransferStatus status;

    protected TransferAggregate() {
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        if (command.beneficiaryId() == null || command.beneficiaryId().isBlank()
                || command.sourceRib() == null || command.sourceRib().isBlank() || command.type() == null) {
            throw new InvalidTransferException("Le bénéficiaire, le RIB source et le type sont obligatoires.");
        }
        BigDecimal amount = command.amount();
        if (amount == null || amount.compareTo(MINIMUM_EXCLUSIVE) <= 0) {
            throw new InvalidTransferException("Le montant doit être strictement supérieur à 100 DH.");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new InvalidTransferException("Le montant ne peut pas comporter de fraction de centime.");
        }
        if (!hasSufficientBalance(amount)) {
            throw new InvalidTransferException("Le solde du compte source est insuffisant.");
        }
        apply(new TransferCreatedEvent(command.id(), command.beneficiaryId(), command.sourceRib(),
                amount, command.description(), Instant.now(), command.type(), TransferStatus.PENDING));
    }

    private boolean hasSufficientBalance(BigDecimal amount) {
        // Pour le POC, le service bancaire simulé retourne le même solde pour chaque compte.
        return amount.compareTo(SIMULATED_BALANCE) <= 0;
    }

    @CommandHandler
    public void handle(ChangeTransferStatusCommand command) {
        if (status != TransferStatus.PENDING) {
            throw new InvalidTransferException("Un virement à l'état " + status + " ne peut plus être modifié.");
        }
        if (command.status() == null || command.status() == TransferStatus.PENDING) {
            throw new InvalidTransferException("État attendu : EXECUTED, REJECTED ou CANCELED.");
        }
        apply(new TransferStatusChangedEvent(id, command.status()));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        id = event.getId();
        status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(TransferStatusChangedEvent event) {
        status = event.getStatus();
    }
}
