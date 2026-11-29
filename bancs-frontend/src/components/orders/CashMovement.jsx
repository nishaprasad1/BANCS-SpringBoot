
import { useEffect, useState } from "react";

import {
    getAllCashMovements
} from "../../services/orderService";

function CashMovement() {

    const [movements, setMovements] = useState([]);

    const [loading, setLoading] = useState(false);

    const loadMovements = async () => {

        setLoading(true);

        try {

            const response = await getAllCashMovements();

            setMovements(response.data || []);

        } catch (error) {

            console.log(error);

            alert("Unable to fetch Cash Movements");

        } finally {

            setLoading(false);

        }
    };

    useEffect(() => {

        loadMovements();

    }, []);

    return (

        <div className="card">

            <h2>Cash Movement</h2>

            <button onClick={loadMovements} disabled={loading}>
                {loading ? "Loading..." : "Refresh Cash Movements"}
            </button>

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

                        {movements.length > 0 ? (

                            movements.map((movement, index) => (

                                <tr key={movement.cashMvmntId ?? movement.Cash_Mvmnt_Id ?? index}>

                                    <td>
                                        {movement.cashMvmntId ?? movement.Cash_Mvmnt_Id}
                                    </td>

                                    <td>
                                        {movement.orderId}
                                    </td>

                                    <td>
                                        {movement.custId ?? movement.cust_id}
                                    </td>

                                    <td>
                                        {movement.amount ?? movement.Amount}
                                    </td>

                                    <td>
                                        {movement.crDrFlag ?? movement.CR_DR_FLAG}
                                    </td>

                                </tr>

                            ))

                        ) : (

                            <tr>
                                <td colSpan="5">
                                    {loading ? "Loading..." : "No Cash Movements Found"}
                                </td>
                            </tr>

                        )}

                    </tbody>

                </table>

            </div>

        </div>

    );

}

export default CashMovement;
