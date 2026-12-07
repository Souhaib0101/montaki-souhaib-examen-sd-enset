package net.montaki.transferservice.commands.dto;

import net.montaki.coreapi.enums.TransferStatus;

public record ChangeTransferStatusRequestDTO(TransferStatus status) {
}
