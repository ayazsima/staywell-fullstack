import apiClient from "../config/api-client";

export const getGoals = () => {
    return apiClient.get("/goals");
};

export const getHabits = (goalId) => {
    return apiClient.get("/suggestions/habits", {
        params: { goalId }
    });
};

export const getActivities = (goalId, durationMinutes) => {
    return apiClient.get("/suggestions/activities", {
        params: { goalId, durationMinutes }
    });
};

export const getSupplements = (goalId) => {
    return apiClient.get("/suggestions/supplements", {
        params: { goalId }
    });
};