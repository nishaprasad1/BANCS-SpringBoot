import { useEffect, useState } from "react";

import {
    getAllInstruments
} from "../../services/instrumentService";

function InstrumentTable() {

    const [instruments, setInstruments] =
        useState([]);

    useEffect(() => {

        getAllInstruments()

            .then(response => {

                console.log(
                    "Instrument Response:",
                    response.data
                );

                if (
                    Array.isArray(response.data)
                ) {

                    setInstruments(
                        response.data
                    );

                } else {

                    console.log(
                        "Data is not array"
                    );

                    setInstruments([]);

                }

            })

            .catch(error => {

                console.log(error);

            });

    }, []);

    return (

        <div className="card">

            <h2>
                Instrument List
            </h2>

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

                        Array.isArray(
                            instruments
                        )

                        &&

                        instruments.map(
                            instrument => (

                                <tr
                                    key={
                                        instrument.instrmntId
                                    }
                                >

                                    <td>
                                        {
                                            instrument.instrmntId
                                        }
                                    </td>

                                    <td>
                                        {
                                            instrument.isin
                                        }
                                    </td>

                                    <td>
                                        {
                                            instrument.shrtName
                                        }
                                    </td>

                                    <td>
                                        {
                                            instrument.currency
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

export default InstrumentTable;