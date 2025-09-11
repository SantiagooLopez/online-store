package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "PAYMENTS",
       indexes = {
           @Index(name = "ix_pay_order", columnList = "order_id"),
           @Index(name = "ix_pay_created", columnList = "created_at")
       })
@Getter @Setter @NoArgsConstructor
public class PaymentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "auth_code", length = 60)
    private String authCode;

    @Column(nullable = false, length = 20)
    private String status;    // APPROVED / DECLINED / ERROR

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "error_msg", length = 500)
    private String errorMsg;
}
