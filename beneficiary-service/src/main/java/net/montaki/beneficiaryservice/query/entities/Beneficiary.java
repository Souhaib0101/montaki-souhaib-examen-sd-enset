package net.montaki.beneficiaryservice.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.montaki.coreapi.enums.PersonType;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {

    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String rib;

    @Enumerated(EnumType.STRING)
    private PersonType personType;
}
