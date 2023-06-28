import {Provider} from "react-redux";
import { BrowserRouter } from 'react-router-dom';
import './App.css';
import Router from "./routes";
import {store} from "./store";
import LoginPage from "./pages/Login";
import {Navigation, Route} from "@mui/icons-material";
import {Switch} from "@mui/material";

function RegisterPage() {
    return null;
}

function HomePage() {
    return null;
}

function App() {
  return (
      <div>

          <Provider store={store}>
              <Navigation />
              <Switch>
                  <Route path="/register">
                      <RegisterPage />
                  </Route>
                  <Route path={["/", "/login"]} exact>
                      <LoginPage />
                  </Route>
                  <Route path="/home">
                      <HomePage />
                  </Route>
              </Switch>
          </Provider>
      </div>
  );
}

export default App;
