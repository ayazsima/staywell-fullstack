import apiClient from "../config/api-client";

export const savePlan = (plan) => {
    return apiClient.post("/plans", plan);
};

export const getSavedPlans = () => {
    return apiClient.get("/plans");
};

export const deletePlan = (id) => {
    return apiClient.delete(`/plans/${id}`);
};

export const updatePlan = (id, name) => {
    return apiClient.put(`/plans/${id}`, { name });
};

export const updateActivity = (planId, activityId, completed) => {
    return apiClient.put(`/plans/${planId}/activities/${activityId}`, { completed });
}