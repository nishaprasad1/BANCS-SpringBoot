
import { useNavigate } from "react-router-dom";
import authService from "../services/authService";

function LogoutButton() {

    const navigate = useNavigate();

    const handleLogout = () => {

        authService.logout();

        navigate("/login", { replace: true });
    };

    return (
        <button onClick={handleLogout}>
            Logout
        </button>
    );
}

export default LogoutButton;
