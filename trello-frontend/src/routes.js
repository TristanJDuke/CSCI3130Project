import LogoOnlyLayout from "./layout/LogoOnlyLayout";
import Login from "./pages/Login";
import Register from "./pages/Register";
import CreateworkspacePage from "./Workspace_pages/Createworkspace";
//import ViewSpaces from "./Workspace_pages/Workspace"
import { useRoutes } from "react-router-dom";

export default function Router() {
    return useRoutes([
        {
            path: "/",
            element: <LogoOnlyLayout />,
            children: [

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
                    path: "/createworkspacePage",
                     element: <CreateworkspacePage/>
                },
                
            ],
        },
    ]);
}

