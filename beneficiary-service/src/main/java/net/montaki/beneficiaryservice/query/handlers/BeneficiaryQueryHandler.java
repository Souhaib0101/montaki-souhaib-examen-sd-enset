package net.montaki.beneficiaryservice.query.handlers;

import lombok.AllArgsConstructor;
import net.montaki.beneficiaryservice.query.entities.Beneficiary;
import net.montaki.beneficiaryservice.query.repositories.BeneficiaryRepository;
import net.montaki.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.montaki.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class BeneficiaryQueryHandler {

    private BeneficiaryRepository repository;

    @QueryHandler
    public List<Beneficiary> on(GetAllBeneficiariesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Beneficiary on(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.getId()).orElse(null);
    }
}
