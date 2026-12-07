package net.montaki.beneficiaryservice.commands.commands;

import lombok.Getter;
import lombok.NoArgsConstructor;
import net.montaki.coreapi.enums.PersonType;

@Getter
@NoArgsConstructor
public class CreateBeneficiaryCommand extends BaseCommand<String> {

    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public CreateBeneficiaryCommand(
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
