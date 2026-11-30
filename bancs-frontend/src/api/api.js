// import axios from "axios";

// const api = axios.create({
//     baseURL: "http://localhost:8080",
// });

// export default api;



import axios from "axios";

const api = axios.create({
    baseURL: "http://localhost:8080",
    headers: {
        "Content-Type": "application/json"
    }
});

// Attach JWT automatically to protected API requests
api.interceptors.request.use(
    (config) => {

        const token = sessionStorage.getItem("accessToken");

        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }

        return config;
    },
    (error) => {
        return Promise.reject(error);
    }
);

export default api;
