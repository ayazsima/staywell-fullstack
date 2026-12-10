import apiClient from "../config/api-client";

export const getGoals = () => {
    return apiClient.get("/goals");
};