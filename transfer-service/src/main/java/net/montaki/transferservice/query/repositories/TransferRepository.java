package net.montaki.transferservice.query.repositories;

import net.montaki.transferservice.query.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, String> {
}
