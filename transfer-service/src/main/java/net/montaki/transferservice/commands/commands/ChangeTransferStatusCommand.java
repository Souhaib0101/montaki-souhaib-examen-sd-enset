package net.montaki.transferservice.commands.commands;

import net.montaki.coreapi.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ChangeTransferStatusCommand(@TargetAggregateIdentifier String id, TransferStatus status) {
}
