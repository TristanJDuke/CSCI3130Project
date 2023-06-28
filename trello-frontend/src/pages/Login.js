import LoginForm from "../component/LoginForm";
import { useHistory } from "react-router-dom";
import React, { useState } from 'react';
import { Provider } from 'react-redux';
import { store } from '../store/index';
import { Box } from "@mui/material";
import { useDispatch } from 'react-redux';
import { setUser } from '../store/slices/user/UserSlice';



function LoginPage() {

    const history = useHistory();
    const dispatch = useDispatch();
    const [errorMessage, setErrorMessage] = useState(""); // State variable for error message



    async function handleSubmit(values, setSubmitting) {
        const { email, password } = values;

        try {
            const response = await fetch('http://localhost:3000/workspace/login', {
                method: 'POST',
                body: JSON.stringify({ email, password }),
                headers: {
                    'Content-Type': 'application/json',
                },
            });



            if (response.ok) {
                // Login successful
                dispatch(setUser({ email, password }));
                history.replace('/home');

            } else {

                // Login failed
                console.log('Login failed');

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

                    {errorMessage && <p>{errorMessage}</p>} {/* Display error message if it exists */}

                </Box>

            </div>

        </Provider>

    );

}