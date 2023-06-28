import React from 'react';
import { Form, FormikProvider, useFormik } from "formik";
import { Button, TextField, Grid, Box } from "@mui/material";
import * as Yup from "yup";
import { LoadingButton } from '@mui/lab';
import {Link} from "react-router-dom";

function LoginForm({ onLogin }) {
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
      onLogin(values, setSubmitting);
    }
  });

  const { errors, touched, isSubmitting, handleSubmit, getFieldProps } = formik;

  return (
    <FormikProvider value={formik}>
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
          <Grid>
          <Link to= "/register">Don't have an account? Sign up </Link>
          </Grid>
        </Grid>
      </Form>
    </FormikProvider>
  );
}

export default LoginForm;
