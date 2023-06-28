import "./App.css";
import { store } from "./store";
import { Provider } from "react-redux";
import { BrowserRouter } from 'react-router-dom';
import Router from "./routes";
import { ToastContainer } from "react-toastify";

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

