import { BrowserRouter, Routes, Route } from "react-router-dom";

import Dashboard from "./pages/Dashboard";
import CustomerPage from "./pages/CustomerPage";
import InstrumentPage from "./pages/InstrumentPage";
import OrderPage
from "./pages/OrderPage";
import './App.css';

function App() {

    return (

        <BrowserRouter>

            <Routes>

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

            </Routes>

        </BrowserRouter>

    );

}

export default App;