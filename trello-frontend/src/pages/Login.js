import LoginForm from "../components/LoginForm";
import { useNavigate } from 'react-router-dom';
import React, { useState } from 'react';
import { Provider } from 'react-redux';
import { store } from '../store/index';
import { useDispatch } from 'react-redux';
import { setUser } from '../store/slices/user/UserSlice';
import {  Grid, Box } from "@mui/material";
import { Link } from "react-router-dom";

function LoginPage() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [errorMessage, setErrorMessage] = useState(""); // State variable for error message

  async function handleSubmit(values, setSubmitting) {
    const { email, password } = values;

    try {
      const response = await fetch('http://localhost:9001/users/login', {
        method: 'POST',
        body: JSON.stringify({ email, password }),
        headers: {
          'Content-Type': 'application/json',
        },
      });

      if (response.ok) {
        // Login successful
        dispatch(setUser({ email, password }));
        

        navigate("/workspaces")
      } else {
        // Login failed
        console.log('Login failed');
        setErrorMessage('An error occurred. Please try again later.');
      }
    } catch (error) {
      console.log('Error:', error);
    }
    finally {
       setSubmitting(false);
    }
  }

  return (
    <Provider store={store}>
      <div>
        <Box textAlign="center">
          <h1> Trello </h1>
          <LoginForm onLogin={handleSubmit} />
          {errorMessage && <p>{errorMessage}</p>}
          <Grid item xs={12} sx={{ marginTop: '16px' }}>
            <Link to="/forgotPassword">Forgot Password</Link>
          </Grid>
          <Grid item xs={12} sx={{ marginTop: '16px' }}>
            <Link to="/register">Don't have an account? Sign up</Link>
          </Grid>
          <Link to="/workspaces">Go to Workspaces</Link>
        </Box>

      </div>
    </Provider>
  );
}
export default LoginPage;
