package net.montaki.transferservice.commands.exceptions;

import org.axonframework.commandhandling.CommandExecutionException;

public class InvalidTransferException extends CommandExecutionException {
    public InvalidTransferException(String reason) {
        super(reason, null, reason);
    }
}
