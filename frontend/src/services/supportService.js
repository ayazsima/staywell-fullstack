import apiClient from "../config/api-client";

export const submitSupportRequest = (request) => {
    return apiClient.post("/support", request);
};