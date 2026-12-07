package net.montaki.beneficiaryservice.query.controllers;

import lombok.AllArgsConstructor;
import net.montaki.beneficiaryservice.query.entities.Beneficiary;
import net.montaki.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.montaki.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/beneficiaries")
@AllArgsConstructor
public class BeneficiaryQueryController {

    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiary>> all() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Beneficiary>> byId(
            @PathVariable String id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)
        ).thenApply(beneficiary -> {
            if (beneficiary == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(beneficiary);
        });
    }
}
