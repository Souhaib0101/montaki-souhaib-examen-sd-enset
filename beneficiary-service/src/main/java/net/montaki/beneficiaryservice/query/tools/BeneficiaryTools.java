package net.montaki.beneficiaryservice.query.tools;

import lombok.RequiredArgsConstructor;
import net.montaki.beneficiaryservice.query.entities.Beneficiary;
import net.montaki.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class BeneficiaryTools {
    private final BeneficiaryRepository repository;

    @McpTool(name = "listBeneficiaries", description = "Lister les bénéficiaires enregistrés : identifiant, nom, prénom, type et RIB.")
    public List<Beneficiary> listBeneficiaries() {
        return repository.findAll();
    }

    @McpTool(name = "getBeneficiary", description = "Consulter un bénéficiaire à partir de son identifiant exact.")
    public Beneficiary getBeneficiary(@McpToolParam(description = "Identifiant du bénéficiaire") String id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Bénéficiaire introuvable."));
    }
}
