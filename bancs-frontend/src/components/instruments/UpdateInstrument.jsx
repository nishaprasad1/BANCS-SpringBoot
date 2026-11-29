import { useState } from "react";

import {
    updateInstrument
} from "../../services/instrumentService";

function UpdateInstrument() {

    const [instrmntId, setInstrmntId] =
        useState("");

    const [isin, setIsin] =
        useState("");

    const [shrtName, setShrtName] =
        useState("");

    const [currency, setCurrency] =
        useState("");

    const modifyInstrument = () => {

        let instrument = {

            instrmntId,

            isin,

            shrtName,

            currency

        };

        updateInstrument(instrument)

            .then(() => {

                alert(
                    "Instrument Updated Successfully"
                );

                setInstrmntId("");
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
                Update Instrument
            </h2>

            <input
                type="number"
                placeholder="Instrument ID"
                value={instrmntId}
                onChange={(e) =>
                    setInstrmntId(
                        e.target.value
                    )
                }
            />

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
                onClick={modifyInstrument}
            >
                Update Instrument
            </button>

        </div>

    );

}

export default UpdateInstrument;