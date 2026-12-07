package net.montaki.transferservice.commands.controllers;

import lombok.RequiredArgsConstructor;
import net.montaki.transferservice.commands.commands.ChangeTransferStatusCommand;
import net.montaki.transferservice.commands.commands.CreateTransferCommand;
import net.montaki.transferservice.commands.dto.ChangeTransferStatusRequestDTO;
import net.montaki.transferservice.commands.dto.CreateTransferRequestDTO;
import org.axonframework.commandhandling.CommandExecutionException;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.axonframework.modelling.command.AggregateNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/transfers")
@RequiredArgsConstructor
public class TransferCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<String> create(@RequestBody CreateTransferRequestDTO request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.send(new CreateTransferCommand(id, request.beneficiaryId(), request.sourceRib(),
                request.amount(), request.description(), request.type())).thenApply(result -> id);
    }

    @PutMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public CompletableFuture<Void> changeStatus(@PathVariable String id,
                                                @RequestBody ChangeTransferStatusRequestDTO request) {
        return commandGateway.send(new ChangeTransferStatusCommand(id, request.status()));
    }

    @GetMapping("/events/{id}")
    public List<?> events(@PathVariable String id) {
        return eventStore.readEvents(id).asStream().map(event -> event.getPayload()).toList();
    }

    @ExceptionHandler(CommandExecutionException.class)
    public ResponseEntity<String> commandFailed(CommandExecutionException exception) {
        return exception.<String>getDetails()
                .map(reason -> ResponseEntity.badRequest().body(reason))
                .orElseGet(() -> ResponseEntity.internalServerError().build());
    }

    @ExceptionHandler(AggregateNotFoundException.class)
    public ResponseEntity<Void> transferNotFound() {
        return ResponseEntity.notFound().build();
    }
}
