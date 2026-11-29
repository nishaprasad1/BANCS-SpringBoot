import api from "../api/api";

export const createOrder = (order) =>
    api.post(
        "/order/enterorder",
        order
    );


    // Get all cash movements
export const getAllCashMovements = () =>
    api.get("/movements/cash");


// Get all security movements
export const getAllSecurityMovements = () =>
    api.get("/movements/security");



export const getCashMovementsByOrderId = (orderId) => {
    return api.get(`/movements/order/${encodeURIComponent(orderId)}/cash`);
};

export const getSecurityMovementsByOrderId = (orderId) => {
    return api.get(`/movements/order/${encodeURIComponent(orderId)}/security`);
};