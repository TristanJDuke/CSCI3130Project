import "./App.css";
import { store } from "./store";
import { Provider } from "react-redux";
import { BrowserRouter,  Route } from 'react-router-dom';
import Router from "./routes";
import { ToastContainer } from "react-toastify";
import {Switch} from "@mui/material";
import Workspaces from "./pages/Workspaces";
import WorkspacePage from './pages/WorkspacePage';

function App() {
    return (
        <>
            <Provider store={store}>
                <ToastContainer />
                <BrowserRouter>
                    <Router />
                </BrowserRouter>
            </Provider>
        </>
    );
}

export default App;

