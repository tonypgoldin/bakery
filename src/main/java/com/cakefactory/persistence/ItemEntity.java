package com.cakefactory.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(name="items", schema="cf")
@Entity
@Getter
@Setter
public class ItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="sku", nullable = false, unique = true)
    private String sku;

    @Column(name="name", nullable = false, unique = true)
    private String name;

    @Column(name="code", nullable = false, unique = true)
    private String code;

    @Column(name="description", nullable = false)
    private String description;

    @Column(name="price", nullable = false)
    private BigDecimal price;

    @Column(name="created_at", nullable = false)
    private LocalDateTime createdAt;
}
