import * as Yup from "yup";
import {useState } from "react";
import {Box, Button, Container, IconButton, InputAdornment, Stack, TextField, Typography} from "@mui/material";
import {Form, FormikProvider, useFormik} from "formik";
import {LoadingButton} from "@mui/lab";

import VisibilityIcon from "@mui/icons-material/Visibility";
import VisibilityOffIcon from '@mui/icons-material/VisibilityOff';
import { useDispatch } from "react-redux";
import { setUser } from "../store/slices/user/UserSlice";
import { useNavigate } from "react-router-dom";



export default function Register() {

    const [showPassword, setShowPassword] = useState(false);

    const RegisterSchema = Yup.object().shape({
        firstName: Yup.string()
            .min(2, "Too Short!")
            .max(50, "Too Long!")
            .required("First name required"),
        lastName: Yup.string()
            .min(2, "Too Short!")
            .max(50, "Too Long!")
            .required("Last name required"),
        email: Yup.string()
            .email("Email must be a valid email address")
            .required("Email is required"),
        password: Yup.string()
            .required('Password is required')
            .min(8, "Too Short!")
            .matches(
                /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()])/,
                'Password must contain at least one lowercase letter, one uppercase letter, one number, and one symbol'
            ),
        passwordConfirmation: Yup.string().oneOf(
            [Yup.ref("password"), null],
            "Passwords must match"),
        securityAnswer: Yup.string()
            .required("securityAnswer is required"),
    });

    const dispatch = useDispatch();
    const navigate = useNavigate();



    const formik = useFormik({
        initialValues: {
            firstName: '',
            lastName: '',
            email: '',
            password: '',
            passwordConfirmation: '',
            securityAnswer: '',
        },
        validationSchema: RegisterSchema,
        onSubmit: async (values) => {
            const {email, password, firstName, lastName, securityAnswer} = values;
            console.log(values);

            dispatch(
                setUser({
                    firstName,
                    lastName,
                    email,
                    password,
                    securityAnswer,
                })
            );

            try {
                await fetch('http://localhost:9001/users/save', {
                    method: 'POST',
                    body: JSON.stringify({
                        email,
                        firstName,
                        lastName,
                        password,
                        securityAnswer,
                    }),
                    headers: {
                        'Content-Type': 'application/json',
                    },
                });

                // Registration successful, navigate to the login page
                navigate("/login");
            } catch (error) {
                console.error(error);
                // Handle error if the registration request fails
            }
        },
    });

        const { errors, touched, isSubmitting, handleSubmit, getFieldProps } = formik;

    return (
        <Container maxWidth="sm" sx={{ height: "100%" }}>
            <Box sx={{ mt: 20 }}>
                <Stack spacing={5}>
                    <Box>
                        <Typography
                            variant="h3"
                            sx={{
                                textAlign: "center",
                            }}
                        >
                            Register
                        </Typography>
                    </Box>
                    <FormikProvider value={formik}>
                        <Form autoComplete="off" noValidate onSubmit={handleSubmit}>
                            <Stack spacing={3}>

                            <TextField
                            fullWidth
                            label="First name"
                            {...getFieldProps("firstName")}
                            error={Boolean(touched.firstName && errors.firstName)}
                            helperText={touched.firstName && errors.firstName}
                        />
                        <TextField
                            fullWidth
                            label="Last name"
                            {...getFieldProps("lastName")}
                            error={Boolean(touched.lastName && errors.lastName)}
                            helperText={touched.lastName && errors.lastName}
                        />
                        <TextField
                            fullWidth
                            label="Email"
                            {...getFieldProps("email")}
                            error={Boolean(touched.email && errors.email)}
                            helperText={touched.email && errors.email}
                        />

                        <TextField
                            fullWidth
                            type="password"
                            label="Password"
                            {...getFieldProps("password")}
                            error={Boolean(touched.password && errors.password)}
                            helperText={touched.password && errors.password}
                        />

                        <TextField
                            fullWidth
                            type={showPassword ? "text" : "password"}
                            label="Confirm Password"
                            {...getFieldProps("passwordConfirmation")}
                            InputProps={{
                                endAdornment: (
                                    <InputAdornment position="end">
                                        <IconButton
                                            edge="end"
                                            onClick={() => setShowPassword((prev) => !prev)}>
                                            {showPassword ? (
                                                <VisibilityIcon />
                                            ) : (
                                                <VisibilityOffIcon />
                                            )}
                                        </IconButton>
                                    </InputAdornment>
                                ),
                            }}
                            error={Boolean(
                                touched.passwordConfirmation && errors.passwordConfirmation
                            )}
                            helperText={
                                touched.passwordConfirmation && errors.passwordConfirmation
                            }
                        />
                                <Typography variant="subtitle2"> What is the name of your first pet?</Typography>
                        <TextField
                            fullWidth
                            label="Answer"
                            {...getFieldProps("securityAnswer"
                            )}
                            error={Boolean(touched.securityAnswer && errors.securityAnswer)}
                            helperText={touched.securityAnswer && errors.securityAnswer}
                        />

                        <LoadingButton loading={isSubmitting} fullWidth variants="contained" type="submit">Submit</LoadingButton>
                    </Stack>
                </Form>
            </FormikProvider>
        </Stack>
</Box>
</Container>
);
}
