import api from "../api/api";

export const createCustomer = (customer) =>
    api.post("/createcustomer", customer);

export const updateCustomer = (customer) =>
    api.post("/modifycustomer", customer);

export const getCustomer = (id) =>
    api.get(`/customer/${id}`);

export const getAllCustomers = () =>
    api.get("/allcustomers");

export const getActiveCustomers = () =>
    api.get("/getactivecustomer");

export const removeCustomer = (customer) =>
    api.post("/removecustomer", customer);

// Get customer cash position
export const getCustomerCashPositions = (id) =>
    api.get(`/positions/customer/${id}/cash`);


// Get customer security position
export const getCustomerSecurityPositions = (id) =>
    api.get(`/positions/customer/${id}/security`);

// Search cash movement using Order ID
export const getCashMovementsByOrderId = (orderId) =>
    api.get(`/movements/order/${encodeURIComponent(orderId)}/cash`);


// Search security movement using Order ID
export const getSecurityMovementsByOrderId = (orderId) =>
    api.get(`/movements/order/${encodeURIComponent(orderId)}/security`);