package net.montaki.beneficiaryservice.commands.dto;

import net.montaki.coreapi.enums.PersonType;

public record CreateBeneficiaryRequestDTO(
        String firstName,
        String lastName,
        String rib,
        PersonType personType
) {
}
