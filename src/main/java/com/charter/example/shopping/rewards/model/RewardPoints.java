package com.charter.example.shopping.rewards.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RewardPoints {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer totalPoints;

    @ElementCollection
    @CollectionTable(
            name = "monthly_points",
            joinColumns = @JoinColumn(name = "reward_points_id")
    )
    @MapKeyColumn(name = "month")
    @Column(name = "points")
    private Map<String, Integer> monthlyPoints;
    @OneToOne(mappedBy = "rewardPoints")
    private Customer customer;
}
