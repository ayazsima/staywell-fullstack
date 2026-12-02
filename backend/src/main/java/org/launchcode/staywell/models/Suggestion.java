package org.launchcode.staywell.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "suggestions")
public class Suggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "goal_id", nullable = false)
    private WellnessGoal wellnessGoal;

    @NotBlank
    @Column(nullable = false)
    private String title;

    private String description;

    @NotBlank
    @Column(nullable = false)
    private String category;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    private String tip;

    public Suggestion() {
    }

    public Suggestion(WellnessGoal wellnessGoal,
                      String title,
                      String description,
                      String category,
                      Integer durationMinutes,
                      String tip) {
        this.wellnessGoal = wellnessGoal;
        this.title = title;
        this.description = description;
        this.category = category;
        this.durationMinutes = durationMinutes;
        this.tip = tip;
    }

}
