package net.montaki.transferservice.query.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.montaki.coreapi.enums.TransferStatus;
import net.montaki.coreapi.enums.TransferType;
import net.montaki.coreapi.events.TransferCreatedEvent;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transfers")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Transfer {
    @Id
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;
    @Lob
    private String description;
    private Instant date;
    @Enumerated(EnumType.STRING)
    private TransferType type;
    @Setter
    @Enumerated(EnumType.STRING)
    private TransferStatus status;

    public Transfer(TransferCreatedEvent event) {
        id = event.getId();
        beneficiaryId = event.getBeneficiaryId();
        sourceRib = event.getSourceRib();
        amount = event.getAmount();
        description = event.getDescription();
        date = event.getDate();
        type = event.getType();
        status = event.getStatus();
    }
}
