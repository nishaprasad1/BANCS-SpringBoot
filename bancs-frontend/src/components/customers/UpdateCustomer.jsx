import { useState } from "react";

import {
    updateCustomer
} from "../../services/customerService";

function UpdateCustomer() {

    const [custId, setCustId] =
        useState("");

    const [firstName, setFirstName] =
        useState("");

    const [lastName, setLastName] =
        useState("");

    const [email, setEmail] =
        useState("");

    const [status, setStatus] =
        useState("");

    const modifyCustomer = () => {

        let customer = {

            cust_id: custId,

            firstName,

            lastName,

            email,

            status

        };

        updateCustomer(customer)

            .then(() => {

                alert(
                    "Customer Updated Successfully"
                );

            })

            .catch(error => {

                console.log(error);

            });

    };

    return (

        <div className="card">

            <h2>
                Update Customer
            </h2>

            <input
                type="number"
                placeholder="Customer ID"
                value={custId}
                onChange={(e) =>
                    setCustId(e.target.value)
                }
            />

            <input
                type="text"
                placeholder="First Name"
                value={firstName}
                onChange={(e) =>
                    setFirstName(e.target.value)
                }
            />

            <input
                type="text"
                placeholder="Last Name"
                value={lastName}
                onChange={(e) =>
                    setLastName(e.target.value)
                }
            />

            <input
                type="email"
                placeholder="Email"
                value={email}
                onChange={(e) =>
                    setEmail(e.target.value)
                }
            />

            <select
                value={status}
                onChange={(e) =>
                    setStatus(e.target.value)
                }
            >

                <option value="">
                    Select Status
                </option>

                <option value="ACTIVE">
                    ACTIVE
                </option>

                <option value="INACTIVE">
                    INACTIVE
                </option>

            </select>

            <button
                onClick={modifyCustomer}
            >
                Update Customer
            </button>

        </div>

    );

}

export default UpdateCustomer;