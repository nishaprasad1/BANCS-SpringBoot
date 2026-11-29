import { useEffect, useState } from "react";

import {
    getAllCustomers
} from "../../services/customerService";

function CustomerTable() {

    const [customers, setCustomers] =
        useState([]);

    useEffect(() => {

        getAllCustomers()

            .then(response => {

                console.log(
                    "Customer Response:",
                    response.data
                );

                if (
                    Array.isArray(
                        response.data
                    )
                ) {

                    setCustomers(
                        response.data
                    );

                } else {

                    console.log(
                        "Data is not array"
                    );

                    setCustomers([]);

                }

            })

            .catch(error => {

                console.log(error);

            });

    }, []);

    return (

        <div className="card">

            <h2>
                Customer List
            </h2>

            <table>

                <thead>

                    <tr>

                        <th>ID</th>

                        <th>First Name</th>

                        <th>Last Name</th>

                        <th>Email</th>

                        <th>Status</th>

                    </tr>

                </thead>

                <tbody>

                    {

                        Array.isArray(
                            customers
                        )

                        &&

                        customers.map(
                            customer => (

                                <tr
                                    key={
                                        customer.cust_id
                                    }
                                >

                                    <td>
                                        {
                                            customer.cust_id
                                        }
                                    </td>

                                    <td>
                                        {
                                            customer.firstName
                                        }
                                    </td>

                                    <td>
                                        {
                                            customer.lastName
                                        }
                                    </td>

                                    <td>
                                        {
                                            customer.email
                                        }
                                    </td>

                                    <td>
                                        {
                                            customer.status
                                        }
                                    </td>

                                </tr>

                            )
                        )

                    }

                </tbody>

            </table>

        </div>

    );

}

export default CustomerTable;