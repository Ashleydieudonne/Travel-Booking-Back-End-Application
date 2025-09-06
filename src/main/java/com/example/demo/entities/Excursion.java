package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "excursions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Excursion {
    @Id
    @Column(name = " excursion_id")
    @JsonProperty("id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = " excursion_title")
    @JsonProperty("excursion_title")
    private String excursionTitle;

    @ManyToOne
    @JoinColumn(name = "vacation_id")
    private Vacation vacation;

    @Column(name = "excursion_price")
    @JsonProperty("excursion_price")
    private BigDecimal excursion_price;

    @Column(name = "image_url")
    @JsonProperty("image_URL")
    private String image_URL;

    @Column(name = "create_date")
    @JsonProperty("create_date")
    private LocalDateTime create_date;

    @Column(name = "last_update")
    @JsonProperty("last_update")
    private LocalDateTime last_update;

    @ManyToMany(mappedBy = "excursions", cascade = CascadeType.ALL)
    private Set<CartItem> cartItems = new HashSet<>();


}