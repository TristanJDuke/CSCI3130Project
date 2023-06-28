import { useNavigate } from "react-router-dom";
import React, { useState } from 'react';
import { Provider } from 'react-redux';
import { store } from '../store/index';
import {Box, Grid, TextField} from "@mui/material";
import { useDispatch } from 'react-redux';
import { setUser } from '../store/slices/user/UserSlice';
import {Form, FormikProvider, useFormik} from "formik";
import * as Yup from "yup";
import {LoadingButton} from "@mui/lab";



function LoginPage() {

    const navigate = useNavigate();
    const dispatch = useDispatch();
    const [errorMessage, setErrorMessage] = useState(""); // State variable for error message

    const LoginSchema = Yup.object().shape({
        email: Yup.string()
            .email("Email must be a valid email address")
            .required("Email is required"),
        password: Yup.string().required("Password is required"),

    });

    const formik = useFormik({

        initialValues: {
            email: '',
            password: '',
        },

        validationSchema: LoginSchema,
        onSubmit: (values, { setSubmitting }) => {
            //onLogin(values, setSubmitting);
        }
    });

    const { errors, touched, isSubmitting, handleSubmit, getFieldProps } = formik;


    // async function handleSubmit(values, setSubmitting) {
    //     const { email, password } = values;
    //
    //     try {
    //         const response = await fetch('http://localhost:3000/workspace/login', {
    //             method: 'POST',
    //             body: JSON.stringify({ email, password }),
    //             headers: {
    //                 'Content-Type': 'application/json',
    //             },
    //         });
    //
    //
    //
    //         if (response.ok) {
    //             // Login successful
    //             dispatch(setUser({ email, password }));
    //             navigate.replace('/home');
    //
    //         } else {
    //
    //             // Login failed
    //             console.log('Login failed');
    //
    //         }
    //
    //     } catch (error) {
    //         console.log('Error:', error);
    //     }
    //
    //     finally {
    //         setSubmitting(false);
    //     }
    //
    // }


    return (
        <FormikProvider value={formik}>
            <div>
                <Box textAlign="center">
                    <h1>Trello</h1>
                    <Form autoComplete='off' noValidate onSubmit={handleSubmit}>
                        <Grid container spacing={2} justifyContent="center" alignItems="center">
                            <Grid item xs={12}>

                                <TextField
                                    fullWidth
                                    label="Email"
                                    size="small"
                                    sx={{ width: 300 }}
                                    {...getFieldProps("email")}
                                    error={Boolean(touched.email && errors.email)}
                                    helperText={touched.email && errors.email}
                                />

                            </Grid>

                            <Grid item xs={12}>

                                <TextField
                                    fullWidth
                                    label="Password"
                                    size="small"
                                    sx={{ width: 300 }}
                                    {...getFieldProps("password")}
                                    error={Boolean(touched.password && errors.password)}
                                    helperText={touched.password && errors.password}
                                />

                            </Grid>
                            <Grid item xs={12}>
                                <Box textAlign="center">
                                    <LoadingButton loading={isSubmitting} type="submit" variant="contained" sx={{ width: 300 }}>
                                        Login
                                    </LoadingButton>
                                </Box>
                            </Grid>
                        </Grid>
                    </Form>
                </Box>
            </div>
        </FormikProvider>
        
    );
}
export default LoginPage;