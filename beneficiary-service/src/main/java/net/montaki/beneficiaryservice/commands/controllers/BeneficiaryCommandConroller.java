package net.montaki.beneficiaryservice.commands.controllers;

import lombok.AllArgsConstructor;
import net.montaki.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.montaki.beneficiaryservice.commands.dto.CreateBeneficiaryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaries")
@AllArgsConstructor
public class BeneficiaryCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> create(
            @RequestBody CreateBeneficiaryRequestDTO request) {

        return commandGateway.send(
                new CreateBeneficiaryCommand(
                        UUID.randomUUID().toString(),
                        request.firstName(),
                        request.lastName(),
                        request.rib(),
                        request.personType()
                )
        );
    }

    @GetMapping("/events/{id}")
    public List<?> events(@PathVariable String id) {
        return eventStore.readEvents(id)
                .asStream()
                .map(event -> event.getPayload())
                .toList();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }
}
