
import { Link } from "react-router-dom";

import CreateOrder
from "../components/orders/CreateOrder";

import OrderMovementSearch
from "../components/orders/OrderMovementSearch";

function OrderPage() {

    return (

        <div className="container">

            <h1>Order Management</h1>

            <div className="home-container">

                <Link to="/">
                    <button className="home-btn">
                        🏠 Home
                    </button>
                </Link>

            </div>

            {/* Existing Create Order form */}

            <CreateOrder />

            {/* Search Cash and Security Movements */}

            <OrderMovementSearch />

        </div>

    );

}

export default OrderPage;
