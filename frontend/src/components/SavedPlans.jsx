import "./DailyPlan.css";
import Button from "./Button";
import HabitItem from "./HabitItem";

export default function SavedPlans({ savedPlan, handleRemoveSavedPlan }) {
    return (
        <div className="daily-plan">
            <h2>Your Saved Plan</h2>

            <p className="saved-message">
                🎉 Plan Saved!
            </p>

            <h3>
                {savedPlan.goal} - {savedPlan.time === 30 ? "30+" : savedPlan.time} minutes
            </h3>

            <div className="plan-columns">

                <div className="habits-section">
                    <h3>Healthy Habits</h3>

                    <ul className="habit-list">
                        {savedPlan.habits.map((habit) => (
                            <HabitItem
                                key={habit}
                                habit={habit}
                            />
                        ))}
                    </ul>
                </div>

                <div className="activities-section">
                    <h3>Your Plan</h3>

                    <div className="activity-list">
                        {savedPlan.activities.map((activity) => (
                            <p key={activity}>⚡ {activity}</p>
                        ))}
                    </div>
                </div>

                <div className="supplements-section">
                    <h3>Supplements</h3>

                    {savedPlan.supplements.map((supplement) => (
                        <div className="supplements" key={supplement.name}>
                            <h4>🌿{supplement.name}</h4>
                            <p>{supplement.purpose}</p>
                            <p><strong>Tip:</strong> {supplement.tip}</p>
                        </div>
                    ))}
                </div>

            </div>
            <Button
                text="Remove Saved Plan"
                onClick={handleRemoveSavedPlan} />
        </div>
    );
}