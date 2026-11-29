import CreateInstrument from "../components/instruments/CreateInstrument";
import SearchInstrument from "../components/instruments/SearchInstrument";
import UpdateInstrument from "../components/instruments/UpdateInstrument";
import InstrumentTable from "../components/instruments/InstrumentTable";
import { Link } from "react-router-dom";

function InstrumentPage() {

    return (

        <div className="container">

            <h1>Instrument Management</h1>

                <div className="home-container">

                     <Link to="/">
                        <button className="home-btn">
                             🏠 Home
                         </button>
                    </Link>

                </div>

            <CreateInstrument />

            <SearchInstrument />

            <UpdateInstrument />

            <InstrumentTable />

        </div>

    );

}

export default InstrumentPage;