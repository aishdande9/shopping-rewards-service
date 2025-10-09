package com.charter.example.shopping.rewards.model;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "Entity representing a customer's reward points")
public class RewardPoints {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique ID of the reward points record", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Name of the reward record owner", example = "Aishwarya Dande")
    private String name;

    @Schema(description = "Total accumulated reward points", example = "500")
    private Integer totalPoints;

    @ElementCollection
    @CollectionTable(
            name = "monthly_points",
            joinColumns = @JoinColumn(name = "reward_points_id")
    )
    @MapKeyColumn(name = "month")
    @Column(name = "points")
    @Schema(
            description = "Map of reward points earned by the customer per date. Key is a date in 'yyyy-MM-dd' format, value is the points earned on that date.",
            example = "{\"2025-07-21\": 120, \"2025-08-15\": 180, \"2025-09-10\": 150}"
    )
    private Map<String, Integer> monthlyPoints;

    @OneToOne(mappedBy = "rewardPoints")
    @Schema(description = "Associated customer entity", hidden = true)
    private Customer customer;
}
