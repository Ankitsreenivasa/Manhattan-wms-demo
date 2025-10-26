package com.proj.manhattanwmsdemo.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "orders") // 'order' is a reserved word in SQL
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderNumber;
    private String customerName;
    private LocalDateTime orderDate;
    private String status;       // e.g. CREATED, PICKED, SHIPPED

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    private int quantity;
}
