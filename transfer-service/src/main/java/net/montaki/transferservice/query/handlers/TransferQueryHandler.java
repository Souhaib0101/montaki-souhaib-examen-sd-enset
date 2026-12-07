package net.montaki.transferservice.query.handlers;

import lombok.RequiredArgsConstructor;
import net.montaki.transferservice.query.entities.Transfer;
import net.montaki.transferservice.query.queries.GetAllTransfersQuery;
import net.montaki.transferservice.query.queries.GetTransferByIdQuery;
import net.montaki.transferservice.query.repositories.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TransferQueryHandler {
    private final TransferRepository repository;

    @QueryHandler
    public List<Transfer> on(GetAllTransfersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Optional<Transfer> on(GetTransferByIdQuery query) {
        return repository.findById(query.id());
    }
}
