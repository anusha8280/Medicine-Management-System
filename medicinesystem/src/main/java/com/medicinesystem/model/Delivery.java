package com.medicinesystem.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "deliveries")
@Data
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_staff_id")
    private User deliveryStaff;

    private String trackingNumber;
    private LocalDateTime dispatchedAt;
    private LocalDateTime estimatedDelivery;
    private LocalDateTime deliveredAt;
    private String deliveryAddress;
    private String recipientName;
    private String recipientPhone;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        trackingNumber = "TRK" + System.currentTimeMillis();
        if (status == null) {
            status = DeliveryStatus.PENDING;
        }
    }

    public enum DeliveryStatus {
        PENDING, DISPATCHED, IN_TRANSIT, DELIVERED, FAILED
    }
}