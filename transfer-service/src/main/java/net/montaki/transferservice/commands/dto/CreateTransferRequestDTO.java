package net.montaki.transferservice.commands.dto;

import net.montaki.coreapi.enums.TransferType;

import java.math.BigDecimal;

public record CreateTransferRequestDTO(String beneficiaryId, String sourceRib, BigDecimal amount,
                                       String description, TransferType type) {
}
