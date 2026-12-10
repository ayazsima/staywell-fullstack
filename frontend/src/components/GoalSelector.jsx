import "./GoalSelector.css";

export default function GoalSelector({
    goals,
    goalsLoading,
    goalsError,
    selectedGoal,
    setSelectedGoal
}) {
    return (
        <section className="goal-section">
            <h2>What would you like to improve today?</h2>

            {goalsLoading && <p>Loading wellness goals...</p>}

            {goalsError && <p role="alert">{goalsError}</p>}

            <div className="goal-options">
                {goals.map((goal) => (
                    <button
                        className={selectedGoal === goal.name
                            ? "goal-button selected"
                            : "goal-button"}
                        key={goal.id}
                        onClick={() => setSelectedGoal(goal.name)}
                    >
                        {goal.name}
                    </button>
                ))}
            </div>
        </section>
    );
}