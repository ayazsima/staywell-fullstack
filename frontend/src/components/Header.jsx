import { Link } from "react-router-dom";
import "./Header.css";

export default function Header() {
    return (
        <header className="app-container">
            <h1>StayWell</h1>
            <nav className="header-nav">
                <Link to="/">Home</Link>
                <Link to="/about">About</Link>
                <Link to="/saved-plan">Saved Plan</Link>
            </nav>
        </header>
    );
}