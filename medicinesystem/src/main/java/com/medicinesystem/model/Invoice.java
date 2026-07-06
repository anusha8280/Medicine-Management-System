package com.medicinesystem.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
@Data
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    private String invoiceNumber;
    private BigDecimal subtotal;
    private BigDecimal taxAmount;
    private BigDecimal discount;
    private BigDecimal totalAmount;
    private LocalDateTime invoiceDate;
    private LocalDateTime dueDate;
    private String paymentMethod;
    private String paymentStatus;

    @PrePersist
    protected void onCreate() {
        invoiceDate = LocalDateTime.now();
        invoiceNumber = "INV" + System.currentTimeMillis();
        dueDate = invoiceDate.plusDays(7);
        if (paymentStatus == null) {
            paymentStatus = "PENDING";
        }
    }
}