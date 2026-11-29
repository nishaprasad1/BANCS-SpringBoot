
import { useState } from "react";

import {
    getCustomer,
    getCustomerCashPositions,
    getCustomerSecurityPositions
} from "../../services/customerService";

function SearchCustomer() {

    const [id, setId] = useState("");

    const [customer, setCustomer] = useState(null);

    const [cashPositions, setCashPositions] = useState([]);

    const [securityPositions, setSecurityPositions] = useState([]);

    const [loading, setLoading] = useState(false);

    const searchCustomer = async () => {

        if (!id) {
            alert("Please enter Customer ID");
            return;
        }

        setLoading(true);
        setCustomer(null);
        setCashPositions([]);
        setSecurityPositions([]);

        try {

            // Fetch customer details
            const customerResponse = await getCustomer(id);

            setCustomer(customerResponse.data);

            // Fetch cash and security positions
            const [cashResponse, securityResponse] =
                await Promise.all([
                    getCustomerCashPositions(id),
                    getCustomerSecurityPositions(id)
                ]);

            setCashPositions(cashResponse.data || []);

            setSecurityPositions(securityResponse.data || []);

        } catch (error) {

            console.log(error);

            alert("Unable to fetch customer details or positions");

        } finally {

            setLoading(false);

        }
    };

    return (

        <div className="card">

            <h2>Search Customer</h2>

            <input
                type="number"
                placeholder="Customer ID"
                value={id}
                onChange={(e) => setId(e.target.value)}
            />

            <button
                onClick={searchCustomer}
                disabled={loading}
            >
                {loading ? "Searching..." : "Search"}
            </button>

            {customer && (

                <div>

                    <div className="result-card">

                        <h3>Customer Details</h3>

                        <p>
                            ID: {customer.cust_id}
                        </p>

                        <p>
                            Name: {customer.firstName} {customer.lastName}
                        </p>

                        <p>
                            Email: {customer.email}
                        </p>

                        <p>
                            IBAN: {customer.iban || "Not available"}
                        </p>

                        <p>
                            Status: {customer.status}
                        </p>

                    </div>

                    {/* CASH POSITION */}

                    <div className="result-card">

                        <h3>Cash Position</h3>

                        <div className="table-wrapper">

                            <table>

                                <thead>
                                    <tr>
                                        <th>Currency</th>
                                        <th>Cash Balance</th>
                                    </tr>
                                </thead>

                                <tbody>

                                    {cashPositions.length > 0 ? (

                                        cashPositions.map((position, index) => (

                                            <tr key={index}>

                                                <td>
                                                    {position.accountCurrency}
                                                </td>

                                                <td>
                                                    {position.amount ?? position.Amount}
                                                </td>

                                            </tr>

                                        ))

                                    ) : (

                                        <tr>
                                            <td colSpan="2">
                                                No Cash Position Found
                                            </td>
                                        </tr>

                                    )}

                                </tbody>

                            </table>

                        </div>

                    </div>

                    {/* SECURITY POSITION */}

                    <div className="result-card">

                        <h3>Security Position</h3>

                        <div className="table-wrapper">

                            <table>

                                <thead>
                                    <tr>
                                        <th>Instrument ID</th>
                                        <th>ISIN</th>
                                        <th>Short Name</th>
                                        <th>Quantity</th>
                                    </tr>
                                </thead>

                                <tbody>

                                    {securityPositions.length > 0 ? (

                                        securityPositions.map((position, index) => (

                                            <tr key={index}>

                                                <td>
                                                    {position.instrumentId ?? position.instrmntId}
                                                </td>

                                                <td>
                                                    {position.isin}
                                                </td>

                                                <td>
                                                    {position.shrtName}
                                                </td>

                                                <td>
                                                    {position.quantity ?? position.QTY}
                                                </td>

                                            </tr>

                                        ))

                                    ) : (

                                        <tr>
                                            <td colSpan="4">
                                                No Security Position Found
                                            </td>
                                        </tr>

                                    )}

                                </tbody>

                            </table>

                        </div>

                    </div>

                </div>

            )}

        </div>

    );

}

export default SearchCustomer;
