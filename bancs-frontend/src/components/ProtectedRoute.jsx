
import { Navigate, Outlet } from "react-router-dom";
import authService from "../services/authService";

function ProtectedRoute() {

    const authenticated = authService.isAuthenticated();

    if (!authenticated) {
        return <Navigate to="/login" replace />;
    }

    return <Outlet />;
}

export default ProtectedRoute;
