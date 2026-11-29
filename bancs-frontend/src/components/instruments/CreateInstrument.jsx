import { useState } from "react";

import {
    createInstrument
} from "../../services/instrumentService";

function CreateInstrument() {

    const [isin, setIsin] =
        useState("");

    const [shrtName, setShrtName] =
        useState("");

    const [currency, setCurrency] =
        useState("");

    const saveInstrument = () => {

        let instrument = {

            isin,
            shrtName,
            currency

        };

        createInstrument(instrument)

            .then(() => {

                alert(
                    "Instrument Created Successfully"
                );

                setIsin("");
                setShrtName("");
                setCurrency("");

            })

            .catch(error => {

                console.log(error);

            });

    };

    return (

        <div className="card">

            <h2>
                Create Instrument
            </h2>

            <input
                type="text"
                placeholder="ISIN"
                value={isin}
                onChange={(e) =>
                    setIsin(
                        e.target.value
                    )
                }
            />

            <input
                type="text"
                placeholder="Short Name"
                value={shrtName}
                onChange={(e) =>
                    setShrtName(
                        e.target.value
                    )
                }
            />

            <input
                type="text"
                placeholder="Currency"
                value={currency}
                onChange={(e) =>
                    setCurrency(
                        e.target.value
                    )
                }
            />

            <button
                onClick={saveInstrument}
            >
                Create Instrument
            </button>

        </div>

    );

}

export default CreateInstrument;