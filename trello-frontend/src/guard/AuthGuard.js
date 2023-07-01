import React, { useEffect } from "react";
import { useSelector } from "react-redux";
import { Navigate } from "react-router-dom";
import AppLayout from "../layout/AppLayout";

const AuthGuard = ({ component: Component, auth, ...rest }) => {
  const token = useSelector((state) => state.user.authenticate);

  useEffect(() => {
  }, [token]);

  return token ? <AppLayout /> : <Navigate to="/login" />;
};

export default AuthGuard;