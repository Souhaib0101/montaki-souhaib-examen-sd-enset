package net.montaki.coreapi.events;

import lombok.Getter;
import lombok.NoArgsConstructor;
import net.montaki.coreapi.enums.PersonType;

@Getter
@NoArgsConstructor
public class BeneficiaryCreatedEvent extends BaseEvent<String> {

    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public BeneficiaryCreatedEvent(
            String id,
            String firstName,
            String lastName,
            String rib,
            PersonType personType) {

        super(id);
        this.firstName = firstName;
        this.lastName = lastName;
        this.rib = rib;
        this.personType = personType;
    }
}
