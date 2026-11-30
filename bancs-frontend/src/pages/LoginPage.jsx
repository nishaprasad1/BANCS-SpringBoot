
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import authService from "../services/authService";

function LoginPage() {

    const navigate = useNavigate();

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);

    const handleLogin = async (e) => {

        e.preventDefault();

        setError("");
        setLoading(true);

        try {

            await authService.login(username, password);

            // Login successful
            navigate("/", { replace: true });

        } catch (err) {

            if (err.response?.status === 401) {
                setError("Invalid username or password.");
            } else {
                setError(
                    "Unable to connect to the server. Please try again."
                );
            }

        } finally {
            setLoading(false);
        }
    };

    return (

        <div className="login-container">

            <form className="login-card" onSubmit={handleLogin}>

                <h1>BANCS Application</h1>

                <p>Please sign in to continue</p>

                {error && (
                    <div className="login-error">
                        {error}
                    </div>
                )}

                <div className="login-field">

                    <label>Username</label>

                    <input
                        type="text"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                        placeholder="Enter username"
                        autoComplete="username"
                        required
                    />

                </div>

                <div className="login-field">

                    <label>Password</label>

                    <input
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        placeholder="Enter password"
                        autoComplete="current-password"
                        required
                    />

                </div>

                <button
                    type="submit"
                    disabled={loading}
                >
                    {loading ? "Signing in..." : "Sign In"}
                </button>

            </form>

        </div>
    );
}

export default LoginPage;
