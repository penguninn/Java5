package com.daipc.assignment.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Product extends AbstractEntity {

    @Builder
    public Product(long id, LocalDateTime createdDate, LocalDateTime modifiedDate, String createdBy, String modifiedBy,
            String name, BigDecimal price, long stock, String image, boolean isActive, String description,
            Category category, List<OrderDetail> orderDetails) {
        super(id, createdDate, modifiedDate, createdBy, modifiedBy);
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.image = image;
        this.isActive = isActive;
        this.description = description;
        this.category = category;
        this.orderDetails = orderDetails;
    }

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    private long stock;

    private String image;

    private boolean isActive;

    private String description;

    @ManyToOne
    private Category category;

    @OneToMany(mappedBy = "product")
    private List<OrderDetail> orderDetails = new ArrayList<>();

    @OneToMany(mappedBy = "product")
    private List<CartItem> cartItems = new ArrayList<>();
}
