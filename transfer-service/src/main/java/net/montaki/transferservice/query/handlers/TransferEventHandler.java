package net.montaki.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import net.montaki.coreapi.events.TransferCreatedEvent;
import net.montaki.coreapi.events.TransferStatusChangedEvent;
import net.montaki.transferservice.query.entities.Transfer;
import net.montaki.transferservice.query.repositories.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
@RequiredArgsConstructor
public class TransferEventHandler {
    private final TransferRepository repository;

    @EventHandler
    public void on(TransferCreatedEvent event) {
        repository.save(new Transfer(event));
    }

    @EventHandler
    public void on(TransferStatusChangedEvent event) {
        Transfer transfer = repository.findById(event.getId()).orElseThrow();
        transfer.setStatus(event.getStatus());
    }
}
