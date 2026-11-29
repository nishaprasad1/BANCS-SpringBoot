import { useState } from "react";

import {
    createCustomer
} from "../../services/customerService";

function CreateCustomer() {

    const [firstName, setFirstName] =
        useState("");

    const [lastName, setLastName] =
        useState("");

    const [email, setEmail] =
        useState("");

    const [accountCurrency, setAccountCurrency] =
        useState("EUR");

    const [accountType, setAccountType] =
        useState("SAVINGS");

    const saveCustomer = () => {

        let customer = {

            firstName,

            lastName,

            email,

            accountCurrency,

            accountType

        };

        createCustomer(customer)

            .then(() => {

                alert(
                    "Customer & Account Created Successfully"
                );

                setFirstName("");
                setLastName("");
                setEmail("");

                setAccountCurrency("EUR");

                setAccountType("SAVINGS");

            })

            .catch(error => {

                console.log(error);

            });

    };

    return (

        <div className="card">

            <h2>
                Create Customer
            </h2>

            <input
                type="text"
                placeholder="First Name"
                value={firstName}
                onChange={(e) =>
                    setFirstName(
                        e.target.value
                    )
                }
            />

            <input
                type="text"
                placeholder="Last Name"
                value={lastName}
                onChange={(e) =>
                    setLastName(
                        e.target.value
                    )
                }
            />

            <input
                type="email"
                placeholder="Email"
                value={email}
                onChange={(e) =>
                    setEmail(
                        e.target.value
                    )
                }
            />

            <br />

            <select
                value={accountCurrency}
                onChange={(e) =>
                    setAccountCurrency(
                        e.target.value
                    )
                }
            >

                <option value="EUR">
                    EUR
                </option>

                <option value="USD">
                    USD
                </option>

                <option value="GBP">
                    GBP
                </option>

                <option value="CHF">
                    CHF
                </option>

            </select>

            <select
                value={accountType}
                onChange={(e) =>
                    setAccountType(
                        e.target.value
                    )
                }
            >

                <option value="SAVINGS">
                    SAVINGS
                </option>

                <option value="CURRENT">
                    CURRENT
                </option>

            </select>

            <br />

            <button
                onClick={saveCustomer}
            >
                Create Customer
            </button>

        </div>

    );

}

export default CreateCustomer;