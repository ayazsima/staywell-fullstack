package org.launchcode.staywell.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "plan_activities")
public class PlanActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "saved_plan_id", nullable = false)
    private SavedPlan savedPlan;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "suggestion_id", nullable = false)
    private Suggestion suggestion;

    @Column(nullable = false)
    private boolean completed = false;
    public PlanActivity() {
    }

    public PlanActivity(SavedPlan savedPlan, Suggestion suggestion) {
        this.savedPlan = savedPlan;
        this.suggestion = suggestion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public SavedPlan getSavedPlan() {
        return savedPlan;
    }

    public void setSavedPlan(SavedPlan savedPlan) {
        this.savedPlan = savedPlan;
    }

    public Suggestion getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(Suggestion suggestion) {
        this.suggestion = suggestion;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
