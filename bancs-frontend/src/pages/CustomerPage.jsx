import CreateCustomer from "../components/customers/CreateCustomer";
import UpdateCustomer from "../components/customers/UpdateCustomer";
import SearchCustomer from "../components/customers/SearchCustomer";
import RemoveCustomer from "../components/customers/RemoveCustomer";
import CustomerTable from "../components/customers/CustomerTable";
import { Link } from "react-router-dom";

function CustomerPage() {

    return (

        <div className="container">

            <h1>Customer Management</h1>

            <div className="home-container">

                <Link to="/">
                     <button className="home-btn">
                         🏠 Home
                    </button>
                 </Link>

            </div>

            <CreateCustomer /> 

            <SearchCustomer />           

            <UpdateCustomer />

            <RemoveCustomer />

            <CustomerTable />

        </div>

    );

}

export default CustomerPage;