
import { useEffect, useState } from "react";

import {
    getAllSecurityMovements
} from "../../services/orderService";

function SecurityMovement() {

    const [movements, setMovements] = useState([]);

    const [loading, setLoading] = useState(false);

    const loadMovements = async () => {

        setLoading(true);

        try {

            const response = await getAllSecurityMovements();

            setMovements(response.data || []);

        } catch (error) {

            console.log(error);

            alert("Unable to fetch Security Movements");

        } finally {

            setLoading(false);

        }
    };

    useEffect(() => {

        loadMovements();

    }, []);

    return (

        <div className="card">

            <h2>Security Movement</h2>

            <button onClick={loadMovements} disabled={loading}>
                {loading ? "Loading..." : "Refresh Security Movements"}
            </button>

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

                        {movements.length > 0 ? (

                            movements.map((movement, index) => (

                                <tr key={movement.secMvmntId ?? movement.Sec_Mvmnt_Id ?? index}>

                                    <td>
                                        {movement.secMvmntId ?? movement.Sec_Mvmnt_Id}
                                    </td>

                                    <td>
                                        {movement.orderId}
                                    </td>

                                    <td>
                                        {movement.custId ?? movement.cust_id}
                                    </td>

                                    <td>
                                        {movement.instrumentId ?? movement.instrmntId}
                                    </td>

                                    <td>
                                        {movement.isin}
                                    </td>

                                    <td>
                                        {movement.shrtName}
                                    </td>

                                    <td>
                                        {movement.quantity ?? movement.Quantity}
                                    </td>

                                    <td>
                                        {movement.crDrFlag ?? movement.CR_DR_FLAG}
                                    </td>

                                </tr>

                            ))

                        ) : (

                            <tr>
                                <td colSpan="8">
                                    {loading ? "Loading..." : "No Security Movements Found"}
                                </td>
                            </tr>

                        )}

                    </tbody>

                </table>

            </div>

        </div>

    );

}

export default SecurityMovement;
