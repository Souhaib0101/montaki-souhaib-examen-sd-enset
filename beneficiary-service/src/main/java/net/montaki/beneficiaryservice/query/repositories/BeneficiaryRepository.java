package net.montaki.beneficiaryservice.query.repositories;

import net.montaki.beneficiaryservice.query.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository
        extends JpaRepository<Beneficiary, String> {
}
