package net.montaki.transferservice.query.tools;

import lombok.RequiredArgsConstructor;
import net.montaki.transferservice.query.entities.Transfer;
import net.montaki.transferservice.query.repositories.TransferRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class TransferTools {
    private final TransferRepository repository;

    @McpTool(name = "listTransfers", description = "Lister les virements, leurs bénéficiaires, montants en DH, dates, types et états.")
    public List<Transfer> listTransfers() {
        return repository.findAll();
    }

    @McpTool(name = "getTransfer", description = "Consulter les détails et l'état actuel d'un virement par son identifiant exact.")
    public Transfer getTransfer(@McpToolParam(description = "Identifiant du virement") String id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Virement introuvable."));
    }
}
