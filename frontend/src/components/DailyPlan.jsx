import Button from "./Button";
import HabitItem from "./HabitItem";
import "./DailyPlan.css";
import SupplementItem from "./SupplementItem";

export default function DailyPlan({ planData, handleSavePlan }) {
    return (
        <div className="daily-plan">
            <h2>Your Daily Plan</h2>

            <div className="plan-columns">
                <div className="habits-section">
                    <h3>Healthy Habits</h3>

                    <ul className="habit-list">
                        {planData.habits.map((habit) => (
                            <HabitItem
                                key={habit}
                                habit={habit}
                            />
                        ))}
                    </ul>
                </div>

                <div className="activities-section">
                    <h3>
                        Your {planData.time === 30 ? "30+" : planData.time} Minute Plan
                    </h3>

                    <div className="activity-list">
                        {planData.activities.map((activity) => (
                            <p key={activity}>
                                ⚡ {activity}
                            </p>
                        ))}
                    </div>
                </div>

                <div className="supplements-section">
                    <h3>Supplements</h3>

                    {planData.supplements.map((supplement) => (
                        <SupplementItem
                            key={supplement.name}
                            name={supplement.name}
                            description={supplement.purpose}
                            tip={supplement.tip}
                        />
                    ))}
                </div>
            </div>

            <Button
                text="Save This Plan"
                onClick={handleSavePlan}
            />
        </div>
    );
}