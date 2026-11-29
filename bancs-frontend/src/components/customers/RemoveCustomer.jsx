import { useState } from "react";

import {
    removeCustomer
} from "../../services/customerService";

function RemoveCustomer() {

    const [custId, setCustId] =
        useState("");

    const removeCustomerHandler = () => {

        if (
            !window.confirm(
                "Are you sure you want to remove this customer?"
            )
        ) {
            return;
        }

  

        let customer = {

            cust_id: custId

        };

     

        removeCustomer(customer)

            .then(() => {

                alert(
                    "Customer Removed Successfully"
                );

                setCustId("");

            })

            .catch(error => {

                console.log(error);

            });

    };

    return (

        <div className="card">

            <h2>
                Remove Customer
            </h2>

            <input
                type="number"
                placeholder="Customer ID"
                value={custId}
                onChange={(e) =>
                    setCustId(
                        e.target.value
                    )
                }
            />

            <button
                onClick={removeCustomerHandler}
            >
                Remove Customer
            </button>

        </div>

    );

}

export default RemoveCustomer;