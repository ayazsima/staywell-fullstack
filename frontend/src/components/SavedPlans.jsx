import "./DailyPlan.css";

export default function SavedPlans({
    savedPlans,
    savedPlansError
}) {
    return (
        <div className="daily-plan">
            <h2>Your Saved Plans</h2>

            {savedPlansError && (
                <p role="alert">{savedPlansError}</p>
            )}

            {!savedPlansError && savedPlans.length === 0 && (
                <p id="no-saved-plan">No saved plans yet.</p>
            )}

            {savedPlans.map((plan) => (
                <section className="activities-section" key={plan.id}>
                    <h3>{plan.name}</h3>

                    <p>Goal: {plan.goalName}</p>
                    <p>Duration: {plan.durationMinutes} minutes</p>

                    <div className="activity-list">
                        {plan.activities.map((activity) => (
                            <p key={activity.id}>
                                ⚡ {activity.title}
                            </p>
                        ))}
                    </div>
                </section>
            ))}
        </div>
    );
}