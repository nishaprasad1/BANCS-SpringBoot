
import { useState } from "react";

import {
    getCashMovementsByOrderId,
    getSecurityMovementsByOrderId
} from "../../services/orderService";

function OrderMovementSearch() {

    const [orderId, setOrderId] = useState("");

    const [cashMovements, setCashMovements] = useState([]);

    const [securityMovements, setSecurityMovements] = useState([]);

    const [loading, setLoading] = useState(false);

    const [searched, setSearched] = useState(false);

    const [error, setError] = useState("");
    

    const searchMovements = async () => {

        const searchId = orderId.trim();

        if (!searchId) {
            alert("Please enter Order ID");
            return;
        }

        setLoading(true);
        setSearched(false);
        setError("");

        setCashMovements([]);
        setSecurityMovements([]);

        try {

            const [cashResponse, securityResponse] =
                await Promise.all([
                    getCashMovementsByOrderId(searchId),
                    getSecurityMovementsByOrderId(searchId)
                ]);

            setCashMovements(cashResponse.data || []);

            setSecurityMovements(securityResponse.data || []);

            setSearched(true);

        } catch (err) {

            console.error("Movement search failed:", err);

            setError(
                "Unable to retrieve movements. Please check the Order ID and try again."
            );

        } finally {

            setLoading(false);

        }
    };

    return (

        <div className="card">

            <h2>Search Order Movements</h2>

            <div className="order-search-container">

                <input
                    type="text"
                    placeholder="Enter Order ID (e.g. ORD0103E898)"
                    value={orderId}
                    onChange={(e) => setOrderId(e.target.value)}
                    onKeyDown={(e) => {
                        if (e.key === "Enter") {
                            searchMovements();
                        }
                    }}
                />

                <button
                    onClick={searchMovements}
                    disabled={loading}
                >
                    {loading ? "Searching..." : "Search"}
                </button>

            </div>

            {error && (
                <p className="error-message">
                    {error}
                </p>
            )}

            {searched && (

                <div className="movement-results">

                    <h3>Cash Movement</h3>

                    <div className="table-wrapper">

                        <table>

                            <thead>
                                <tr>
                                    <th>Movement ID</th>
                                    <th>Order ID</th>
                                    <th>Customer ID</th>
                                    <th>Amount</th>
                                    <th>CR / DR</th>
                                </tr>
                            </thead>

                            <tbody>

                                {cashMovements.length > 0 ? (

                                    cashMovements.map((movement, index) => (

                                        <tr key={movement.cashMvmntId ?? index}>

                                            <td>{movement.cashMvmntId}</td>

                                            <td>{movement.orderId}</td>

                                            <td>{movement.custId}</td>

                                            <td>{movement.amount}</td>

                                            <td>{movement.crDrFlag}</td>

                                        </tr>

                                    ))

                                ) : (

                                    <tr>
                                        <td colSpan="5">
                                            No Cash Movement Found for this Order
                                        </td>
                                    </tr>

                                )}

                            </tbody>

                        </table>

                    </div>

                    <h3>Security Movement</h3>

                    <div className="table-wrapper">

                        <table>

                            <thead>
                                <tr>
                                    <th>Movement ID</th>
                                    <th>Order ID</th>
                                    <th>Customer ID</th>
                                    <th>Instrument ID</th>
                                    <th>ISIN</th>
                                    <th>Short Name</th>
                                    <th>Quantity</th>
                                    <th>CR / DR</th>
                                </tr>
                            </thead>

                            <tbody>

                                {securityMovements.length > 0 ? (

                                    securityMovements.map((movement, index) => (

                                        <tr key={movement.secMvmntId ?? index}>

                                            <td>{movement.secMvmntId}</td>

                                            <td>{movement.orderId}</td>

                                            <td>{movement.custId}</td>

                                            <td>{movement.instrumentId}</td>

                                            <td>{movement.isin}</td>

                                            <td>{movement.shrtName}</td>

                                            <td>{movement.quantity}</td>

                                            <td>{movement.crDrFlag}</td>

                                        </tr>

                                    ))

                                ) : (

                                    <tr>
                                        <td colSpan="8">
                                            No Security Movement Found for this Order
                                        </td>
                                    </tr>

                                )}

                            </tbody>

                        </table>

                    </div>

                </div>

            )}

        </div>

    );

}

export default OrderMovementSearch;
