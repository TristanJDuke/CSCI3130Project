import * as Yup from "yup";
import { Form, FormikProvider, useFormik } from "formik";
import { LoadingButton } from "@mui/lab";
import {Box, Grid, Stack, TextField} from "@mui/material";
import { useNavigate } from "react-router-dom";
import { useDispatch } from "react-redux";
import { authenticateUser } from "../store/slices/user/UserThunk";
import { toast } from "react-toastify";

export default function Login() {
    const LoginSchema = Yup.object().shape({
        email: Yup.string()
            .email("Email must be a valid email address")
            .required("Email is required"),
        password: Yup.string().required("Password is required"),
    });

    const navigate = useNavigate()
    const dispatch = useDispatch()

    const formik = useFormik({
        initialValues: {
            email: "",
            password: "",
        },
        validationSchema: LoginSchema,
        onSubmit: async (values) => {
            const { email, password } = values;
            console.log(email, password);
            dispatch(
                authenticateUser({
                    email,
                    password,
                })
            )
                .then((response) => {
                    const { payload } = response;

                    if (!payload) {
                        toast.error("Something went wrong! Try again later");
                        return;
                    }

                    if (payload["status"] !== "SUCCESS") {
                        toast.error(payload["message"]);
                        return;
                    }

                    localStorage.setItem("token", payload["data"]["token"]);

                    navigate("/home");
                })
                .catch((error) => {
                    console.log(error);
                });
        },
    });

    const { errors, touched, isSubmitting, handleSubmit, getFieldProps } = formik;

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
