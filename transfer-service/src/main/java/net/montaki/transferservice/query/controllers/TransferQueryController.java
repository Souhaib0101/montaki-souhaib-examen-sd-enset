package net.montaki.transferservice.query.controllers;

import lombok.RequiredArgsConstructor;
import net.montaki.transferservice.query.entities.Transfer;
import net.montaki.transferservice.query.queries.GetAllTransfersQuery;
import net.montaki.transferservice.query.queries.GetTransferByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/transfers")
@RequiredArgsConstructor
public class TransferQueryController {
    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Transfer>> all() {
        return queryGateway.query(new GetAllTransfersQuery(), ResponseTypes.multipleInstancesOf(Transfer.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Transfer>> byId(@PathVariable String id) {
        return queryGateway.query(new GetTransferByIdQuery(id), ResponseTypes.optionalInstanceOf(Transfer.class))
                .thenApply(ResponseEntity::of);
    }
}
