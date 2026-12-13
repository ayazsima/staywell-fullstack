import { useState, useEffect } from "react";
import { getHabits, getSupplements } from "../services/wellnessService";
import "./DailyPlan.css";
import Button from "./Button";
import HabitItem from "./HabitItem";
import SupplementItem from "./SupplementItem";

export default function SavedPlans({
    savedPlans,
    savedPlansError,
    handleRemoveSavedPlan,
    handleRenamePlan,
    handleActivityCompletion,
    showSavedMessage
}) {
    const [suggestions, setSuggestions] = useState({});
    const [suggestionsError, setSuggestionsError] = useState("");

    const goalIds = [...new Set(savedPlans.map((plan) => plan.goalId))]
        .sort()
        .join(",");

    // Retrieve habits and supplements for saved goals
    useEffect(() => {
        if (!goalIds) return;

        let ignore = false;

        async function loadSuggestions() {
            try {
                const data = {};

                for (const goalId of goalIds.split(",")) {
                    const habitsResponse = await getHabits(goalId);
                    const supplementsResponse = await getSupplements(goalId);

                    data[goalId] = {
                        habits: habitsResponse.data,
                        supplements: supplementsResponse.data
                    };
                }

                if (!ignore) {
                    setSuggestions(data);
                    setSuggestionsError("");
                }
            } catch {
                if (!ignore) {
                    setSuggestionsError("Unable to load suggestions.");
                }
            }
        }

        loadSuggestions();

        return () => {
            ignore = true;
        };
    }, [goalIds]);

    return (
        <div className="daily-plan">
            <h2>Your Saved Plans</h2>
            {showSavedMessage && (
                <p className="saved-message" role="status">
                    🎉 Plan Saved!
                </p>
            )}

            {savedPlansError && (
                <p role="alert">{savedPlansError}</p>
            )}

            {suggestionsError && savedPlans.length > 0 && (
                <p role="alert">{suggestionsError}</p>
            )}

            {!savedPlansError && savedPlans.length === 0 && (
                <p id="no-saved-plan">No saved plans yet.</p>
            )}

            {savedPlans.map((plan) => (
                <section className="saved-plan-card" key={plan.id}>
                    <h3>{plan.name}</h3>

                    <p>Goal: {plan.goalName}</p>
                    <p>Duration: {plan.durationMinutes} minutes</p>

                    <form onSubmit={(event) => {
                        event.preventDefault();

                        const name = event.target.elements.planName.value.trim();

                        if (name) {
                            handleRenamePlan(plan.id, name);
                        }
                    }}>
                        <label>
                            Plan Name:
                            <input
                                type="text"
                                name="planName"
                                defaultValue={plan.name}
                                maxLength={255}
                                required
                            />
                        </label>

                        <Button text="Rename Plan" type="submit" />
                    </form>

                    <div className="plan-columns">

                        <div className="habits-section">
                            <h3>Healthy Habits</h3>

                            <ul className="habit-list">
                                {suggestions[plan.goalId]?.habits.map((habit) => (
                                    <HabitItem
                                        key={habit.id}
                                        habit={habit.title}
                                    />
                                ))}
                            </ul>
                        </div>

                        <div className="activities-section">
                            <h3>Activities</h3>

                            <div className="activity-list">
                                {plan.activities.map((activity) => (
                                    <p key={activity.id}>
                                        <label>
                                            <input
                                                type="checkbox"
                                                checked={activity.completed}
                                                onChange={(event) =>
                                                    handleActivityCompletion(
                                                        plan.id,
                                                        activity.id,
                                                        event.target.checked
                                                    )
                                                }
                                            />
                                            {activity.title}
                                        </label>
                                    </p>
                                ))}
                            </div>
                        </div>

                        <div className="supplements-section">
                            <h3>Supplements</h3>

                            {suggestions[plan.goalId]?.supplements.map((supplement) => (
                                <SupplementItem
                                    key={supplement.id}
                                    name={supplement.title}
                                    description={supplement.description}
                                    tip={supplement.tip}
                                />
                            ))}
                        </div>

                    </div>

                    <Button
                        text="Remove Saved Plan"
                        onClick={() => handleRemoveSavedPlan(plan.id)}
                    />
                </section>
            ))}
        </div>
    );
}