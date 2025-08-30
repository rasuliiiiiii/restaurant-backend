package com.rms.restaurant_backend.entity;

import com.rms.restaurant_backend.enums.TableStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "restaurant_table")
@Getter
@Setter
@NoArgsConstructor
public class RestaurantTableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 16)
    private String code;

    @Column(nullable = false)
    private int seats = 2;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 24)
    private TableStatus status = TableStatus.FREE;
}
