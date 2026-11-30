
import api from "../api/api";

const login = async (username, password) => {

    const response = await api.post("/api/auth/login", {
        username,
        password
    });

    const { accessToken } = response.data;

    // Store JWT for this browser tab session
    sessionStorage.setItem("accessToken", accessToken);

    return response.data;
};

const logout = () => {
    sessionStorage.removeItem("accessToken");
};

const getToken = () => {
    return sessionStorage.getItem("accessToken");
};

const isAuthenticated = () => {
    return !!getToken();
};

const authService = {
    login,
    logout,
    getToken,
    isAuthenticated
};

export default authService;
