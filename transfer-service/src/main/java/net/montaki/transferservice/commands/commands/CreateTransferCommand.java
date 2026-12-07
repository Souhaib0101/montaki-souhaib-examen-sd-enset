package net.montaki.transferservice.commands.commands;

import net.montaki.coreapi.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;

public record CreateTransferCommand(@TargetAggregateIdentifier String id, String beneficiaryId,
                                    String sourceRib, BigDecimal amount, String description, TransferType type) {
}
