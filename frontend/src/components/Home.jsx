import GoalSelector from "./GoalSelector";
import TimeSelector from "./TimeSelector";
import DailyPlan from "./DailyPlan";
import "./Home.css"

export default function Home({
    goals,
    goalsLoading,
    goalsError,
    planData,
    planLoading,
    planError,
    selectedGoal,
    selectedTime,
    handleGoalSelect,
    setSelectedTime,
    handleSavePlan
}) {
    return (
        <>
            <section className="home-intro">
                <div className="home-text">
                    <h2>Build a healthier day with StayWell</h2>

                    <p>
                        Choose your wellness goal and available time to create a personalized daily plan.
                    </p>
                </div>
                <img
                    src="./home.png"
                    alt="Plant, water bottle, and lemon water representing a healthy lifestyle"
                    className="home-image"
                />
            </section>

            <GoalSelector
                goals={goals}
                goalsLoading={goalsLoading}
                goalsError={goalsError}
                selectedGoal={selectedGoal}
                setSelectedGoal={handleGoalSelect}
            />
            {/* Show time options after a goal is selected */}
            {selectedGoal && (
                <TimeSelector
                    selectedTime={selectedTime}
                    setSelectedTime={setSelectedTime}
                />
            )}
            {/* Show the daily plan after goal and time are selected */}
            {selectedGoal && selectedTime && (
                <>
                    {planLoading && <p>Loading your daily plan...</p>}

                    {planError && <p role="alert">{planError}</p>}

                    {!planLoading &&
                        !planError &&
                        planData &&
                        planData.goal === selectedGoal &&
                        planData.time === selectedTime && (
                            <DailyPlan
                                planData={planData}
                                handleSavePlan={handleSavePlan}
                            />
                        )}
                </>
            )}
        </>
    );
}