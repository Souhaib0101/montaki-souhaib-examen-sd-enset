package net.montaki.beneficiaryservice.commands.commands;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@NoArgsConstructor
public abstract class BaseCommand<T> {

    @TargetAggregateIdentifier
    private T id;

    protected BaseCommand(T id) {
        this.id = id;
    }
}
