import { useState } from "react";

import {
    searchInstrument
} from "../../services/instrumentService";

function SearchInstrument() {

    const [shortName, setShortName] =
        useState("");

    const [instruments, setInstruments] =
        useState([]);

    const search = () => {

        searchInstrument(shortName)

            .then(response => {

                setInstruments(
                    response.data
                );

            })

            .catch(error => {

                console.log(error);

            });

    };

    return (

        <div className="card">

            <h2>
                Search Instrument
            </h2>

            <input
                type="text"
                placeholder="Short Name"
                value={shortName}
                onChange={(e) =>
                    setShortName(
                        e.target.value
                    )
                }
            />

            <button
                onClick={search}
            >
                Search
            </button>

            <table>

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>ISIN</th>
                        <th>Short Name</th>
                        <th>Currency</th>
                    </tr>

                </thead>

                <tbody>

                    {
                        instruments.map(
                            instrument => (

                                <tr
                                    key={instrument.instrmntId}
                                >

                                    <td>
                                        {instrument.instrmntId}
                                    </td>

                                    <td>
                                        {instrument.isin}
                                    </td>

                                    <td>
                                        {instrument.shrtName}
                                    </td>

                                    <td>
                                        {instrument.currency}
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

export default SearchInstrument;