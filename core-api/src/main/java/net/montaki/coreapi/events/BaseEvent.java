package net.montaki.coreapi.events;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public abstract class BaseEvent<T> {

    private T id;

    protected BaseEvent(T id) {
        this.id = id;
    }
}
