
import {
    BrowserRouter,
    Routes,
    Route,
    Navigate
} from "react-router-dom";

import Dashboard from "./pages/Dashboard";
import CustomerPage from "./pages/CustomerPage";
import InstrumentPage from "./pages/InstrumentPage";
import OrderPage from "./pages/OrderPage";
import LoginPage from "./pages/LoginPage";

import ProtectedRoute from "./components/ProtectedRoute";

import authService from "./services/authService";

import "./App.css";

function App() {

    return (

        <BrowserRouter>

            <Routes>

                {/* Public login page */}
                <Route
                    path="/login"
                    element={
                        authService.isAuthenticated()
                            ? <Navigate to="/" replace />
                            : <LoginPage />
                    }
                />

                {/* Protected application pages */}
                <Route element={<ProtectedRo
                ute />}>

                    <Route
                        path="/"
                        element={<Dashboard />}
                    />

                    <Route
                        path="/customers"
                        element={<CustomerPage />}
                    />

                    <Route
                        path="/instruments"
                        element={<InstrumentPage />}
                    />

                    <Route
                        path="/orders"
                        element={<OrderPage />}
                    />

                </Route>

                {/* Unknown routes */}
                <Route
                    path="*"
                    element={<Navigate to="/" replace />}
                />

            </Routes>

        </BrowserRouter>

    );
}

export default App;
