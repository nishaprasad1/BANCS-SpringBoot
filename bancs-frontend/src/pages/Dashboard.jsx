import { Link } from "react-router-dom";
import LogoutButton from "../components/LogoutButton";

function Dashboard() {

    return (

        <div className="container">

            <h1>
                BANCS Application
            </h1>

            <div className="card">

                <div className="dashboard-buttons">

                    <Link to="/customers">
                        <button>
                            Customer Management
                        </button>
                    </Link>

                    <Link to="/instruments">
                        <button>
                            Instrument Management
                        </button>
                    </Link>

                    <Link to="/orders">
                        <button>
                            Order Management
                        </button>
                    </Link>

                    
                    <LogoutButton />

                </div>

            </div>

        </div>

    );

}

export default Dashboard;