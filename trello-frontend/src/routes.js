import LogoOnlyLayout from "./layout/LogoOnlyLayout";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Home from "./pages/Home";
//import CreateworkspacePage from "./Workspace_pages/Createworkspace";
import Workspaces from './pages/Workspaces';
import ForgotPassword from "./pages/ForgotPassword";
import WorkspacePage from "./pages/WorkspacePage";
import InviteMembersForm from "./pages/invite";
import { useRoutes } from "react-router-dom";
import AuthGuard from "./guard/AuthGuard";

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
                    element: <Home />
                },
                {
                    path: "/forgotPassword",
                    element: <ForgotPassword/>
                },
                // {
                //     path: "/createworkspacePage",
                //     element: <CreateworkspacePage/>
                // },
                {
                    path: '/workspace/:workspaceId',
                    element: <WorkspacePage />
                },
                {
                    path:'/workspace/:workspaceId/invite',
                    element: <InviteMembersForm />
                },
                
            ],
        },
        {
            path: "/Workspaces",
            element: <AuthGuard />,
            children: [
              {
                index: true,
                element: <Workspaces/>
              },
            ],
          },
          {
            path: "/workspace/:workspaceId",
            element: <AuthGuard />,
            children: [
              {
                index: true,
                element: <WorkspacePage />
              },
            ],
          },
          {
            path: "/workspace/:workspaceId/invite",
            element: <AuthGuard />,
            children: [
              {
                index: true,
                element: <InviteMembersForm />
              },
            ],
          },
    ]);
}

