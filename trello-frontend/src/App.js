import {Provider} from "react-redux";
import { BrowserRouter } from 'react-router-dom';
import './App.css';
import Router from "./routes";
import {store} from "./store";
import LoginPage from "./pages/Login";

function App() {
  return (
      <>
          <Provider store={store}>
              <BrowserRouter>
                  <Router />
              </BrowserRouter>
          </Provider>
      </>
  );
}

export default App;
