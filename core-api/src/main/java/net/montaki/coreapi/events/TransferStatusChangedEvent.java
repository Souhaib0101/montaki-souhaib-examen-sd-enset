package net.montaki.coreapi.events;

import lombok.Getter;
import lombok.NoArgsConstructor;
import net.montaki.coreapi.enums.TransferStatus;

@Getter
@NoArgsConstructor
public class TransferStatusChangedEvent extends BaseEvent<String> {
    private TransferStatus status;

    public TransferStatusChangedEvent(String id, TransferStatus status) {
        super(id);
        this.status = status;
    }
}
