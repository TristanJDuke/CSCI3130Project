import LogoOnlyLayout from "./layout/LogoOnlyLayout";
import Login from "./pages/Login";
import Register from "./pages/Register";
import CreateworkspacePage from "./Workspace_pages/Createworkspace";
import { useRoutes } from "react-router-dom";
import ForgotPassword from "./pages/ForgotPassword";

export default function Router() {
    return useRoutes([
        {
            path: "/",
            element: <LogoOnlyLayout />,
            children: [
                {
                    path: "/", // Set the path to "/"
                    element: <Login />, // Render the Login component
                },
                {
                    path: "/login",
                    element: <Login/>,
                },
                {
                    path: "/register",
                    element: <Register />
                },
                {
                    path: "/home",
                    element: <Register />
                },
                {
                    path: "/forgotPassword",
                    element: <ForgotPassword/>
                },
                {
                    path: "/createworkspacePage",
                    element: <CreateworkspacePage/>
                },
                
            ],
        },
    ]);
}

