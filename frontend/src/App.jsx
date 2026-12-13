import "./App.css";
import { useState, useEffect } from "react";
import { Routes, Route, useNavigate, useLocation } from "react-router-dom";

import SavedPlans from "./components/SavedPlans";
import Header from "./components/Header";
import Footer from "./components/Footer";
import Home from "./components/Home";
import About from "./components/About";

import {
  savePlan,
  getSavedPlans,
  deletePlan,
  updatePlan,
  updateActivity
} from "./services/savedPlanService";

import {
  getGoals,
  getHabits,
  getActivities,
  getSupplements
} from "./services/wellnessService";

function App() {
  const [goals, setGoals] = useState([]);
  const [goalsLoading, setGoalsLoading] = useState(true);
  const [goalsError, setGoalsError] = useState("");
  const [planData, setPlanData] = useState(null);
  const [planLoading, setPlanLoading] = useState(false);
  const [planError, setPlanError] = useState("");
  const [selectedGoal, setSelectedGoal] = useState("");
  const [selectedTime, setSelectedTime] = useState("");
  const [savedPlans, setSavedPlans] = useState([]);
  const [savedPlansError, setSavedPlansError] = useState("");
  const [showSavedMessage, setShowSavedMessage] = useState(false);

  const navigate = useNavigate();
  const location = useLocation();
  const [previousPath, setPreviousPath] = useState(location.pathname);
  // Reset daily plan selection when leaving the Home page
  if (previousPath !== location.pathname) {
    setPreviousPath(location.pathname);

    if (location.pathname !== "/") {
      setSelectedGoal("");
      setSelectedTime("");
      setPlanData(null);
      setPlanError("");
      setPlanLoading(false);
    }
  }

  // Retrieve wellness goals from the backend
  useEffect(() => {
    async function loadGoals() {
      try {
        const response = await getGoals();
        setGoals(response.data);
      } catch {
        setGoalsError("Unable to load wellness goals. Please try again later.");
      } finally {
        setGoalsLoading(false);
      }
    }

    loadGoals();
  }, []);

  // Retrieve daily plan suggestions from the backend
  useEffect(() => {
    if (!selectedGoal || !selectedTime) {
      return;
    }

    const goal = goals.find((goal) => goal.name === selectedGoal);

    if (!goal) {
      return;
    }

    let ignore = false;

    async function loadPlan() {
      setPlanLoading(true);
      setPlanError("");
      setPlanData(null);

      try {
        const [habitsResponse, activitiesResponse, supplementsResponse] =
          await Promise.all([
            getHabits(goal.id),
            getActivities(goal.id, selectedTime),
            getSupplements(goal.id)
          ]);

        if (!ignore) {
          setPlanData({
            goal: selectedGoal,
            time: selectedTime,
            habits: habitsResponse.data.map((habit) => habit.title),
            activities: activitiesResponse.data.map((activity) => activity.title),
            supplements: supplementsResponse.data.map((supplement) => ({
              name: supplement.title,
              purpose: supplement.description,
              tip: supplement.tip
            }))
          });
        }
      } catch {
        if (!ignore) {
          setPlanError("Unable to load your daily plan. Please try again.");
        }
      } finally {
        if (!ignore) {
          setPlanLoading(false);
        }
      }
    }

    loadPlan();

    return () => {
      ignore = true;
    };
  }, [selectedGoal, selectedTime, goals]);

  // Retrieve saved plans from the backend
  useEffect(() => {
    async function loadSavedPlans() {
      try {
        const response = await getSavedPlans();
        setSavedPlans(response.data);
      } catch {
        setSavedPlansError("Unable to load saved plans.");
      }
    }

    loadSavedPlans();
  }, []);

  // Reset plan state when a new goal is selected
  function handleGoalSelect(goal) {
    setSelectedGoal(goal);
    setSelectedTime("");
    setPlanData(null);
    setPlanError("");
    setPlanLoading(false);
  }

  // Reset plan state when the selected duration changes
  function handleTimeSelect(time) {
    if (time === selectedTime) {
      return;
    }

    setSelectedTime(time);
    setPlanData(null);
    setPlanError("");
    setPlanLoading(true);
  }

  // Save the currently generated daily plan
  async function handleSavePlan() {
    if (!planData || planLoading) {
      return;
    }

    const goal = goals.find((goal) => goal.name === selectedGoal);

    const plan = {
      goalId: goal.id,
      name: `${selectedGoal} Plan`,
      durationMinutes: selectedTime
    };

    try {
      const response = await savePlan(plan);

      setSavedPlans((previousPlans) => [
        ...previousPlans,
        response.data
      ]);

      setShowSavedMessage(true);
      navigate("/saved-plan");
    } catch {
      setPlanError("Unable to save your plan. Please try again.");
    }
  }

  useEffect(() => {
    if (!showSavedMessage) return;

    const timer = setTimeout(() => {
      setShowSavedMessage(false);
    }, 4000);

    return () => clearTimeout(timer);
  }, [showSavedMessage]);

  // Delete a saved plan
  async function handleRemoveSavedPlan(id) {
    try {
      await deletePlan(id);

      setSavedPlans((previousPlans) =>
        previousPlans.filter((plan) => plan.id !== id)
      );

      setSavedPlansError("");
    } catch {
      setSavedPlansError("Unable to delete the saved plan.");
    }
  }
  // Rename a saved plan
  async function handleRenamePlan(id, name) {
    try {
      const response = await updatePlan(id, name);

      setSavedPlans((previousPlans) =>
        previousPlans.map((plan) =>
          plan.id === id ? response.data : plan
        )
      );

      setSavedPlansError("");
    } catch {
      setSavedPlansError("Unable to rename the saved plan.");
    }
  }

  // Update activity completion status
  async function handleActivityCompletion(planId, activityId, completed) {
    try {
      const response = await updateActivity(planId, activityId, completed);

      setSavedPlans((previousPlans) =>
        previousPlans.map((plan) =>
          plan.id === planId
            ? {
              ...plan,
              activities: plan.activities.map((activity) =>
                activity.id === activityId ? response.data : activity
              )
            }
            : plan
        )
      );

      setSavedPlansError("");
    } catch {
      setSavedPlansError("Unable to update activity status.");
    }
  }
  // Scroll to the top when navigating to a different page
  useEffect(() => {
    window.scrollTo(0, 0);
  }, [location.pathname]);

  return (
    <>
      <Header />

      <main className="app-container">
        <Routes>
          <Route
            path="/"
            element={
              <Home
                goals={goals}
                goalsLoading={goalsLoading}
                goalsError={goalsError}
                planData={planData}
                planLoading={planLoading}
                planError={planError}
                selectedGoal={selectedGoal}
                selectedTime={selectedTime}
                handleGoalSelect={handleGoalSelect}
                setSelectedTime={handleTimeSelect}
                handleSavePlan={handleSavePlan}
              />
            }
          />

          <Route
            path="/about"
            element={<About />}
          />

          <Route
            path="/saved-plan"
            element={
              <SavedPlans
                savedPlans={savedPlans}
                savedPlansError={savedPlansError}
                handleRemoveSavedPlan={handleRemoveSavedPlan}
                handleRenamePlan={handleRenamePlan}
                handleActivityCompletion={handleActivityCompletion}
                showSavedMessage={showSavedMessage}
              />
            }
          />
        </Routes>
      </main>

      <Footer />
    </>
  );
}

export default App;