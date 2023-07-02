import React, { useState } from 'react';
import { Box, Button, Grid, TextField, Container, IconButton, InputAdornment } from "@mui/material";
import { Link, useNavigate } from 'react-router-dom';
import * as Yup from "yup";
import {Form, FormikProvider, useFormik} from "formik";

import VisibilityIcon from "@mui/icons-material/Visibility";
import VisibilityOffIcon from '@mui/icons-material/VisibilityOff';
import { LoadingButton } from '@mui/lab';


function ForgotPassword() {
  const [email, setEmail] = useState('');
  const [password, setpassword]= useState('');
  const [safequestion, setsafequestion] = useState('');
  const [error, setError] = useState('');
  const navigate = useNavigate();


  const RegisterSchema = Yup.object().shape({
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
        safequestion: Yup.string()
            .required("securityAnswer is required"),
  });


  const formik = useFormik({
    initialValues: {
        email: '',
        safequestion: '',
        password: '',
    },
    validationSchema: RegisterSchema,
    onSubmit: async (values) => {
        const {email, safequestion, password} = values;
        console.log(values);

      }

    });

  const handleAnswerSubmit = async () => {
    try {


      // Call the backend API to validate the user's answer
      const response = await fetch('http://localhost:9001/users/forgot',{
        method: 'PUT',
        body: JSON.stringify({
          email,
          safequestion,
          password
        }),
        headers: {
             'Content-Type': 'application/json'
        }
        
      });
      console.log("reached")
      const data = await response.json();
      

      if (data.success) {
        // Answer is correct, navigate to the home page
        navigate('/login');
      } else {
        setError('Incorrect answer. Please try again.');
      }
    } catch (error) {
      setError('Failed to validate answer.');
    }
  };

  const { errors, touched, isSubmitting, handleSubmit, getFieldProps } = formik;

  return (

    <FormikProvider value={formik}>
      <Container maxWidth="sm" sx={{ height: "100%" }}>
    <Box textAlign="center">
        <h1> Forgot Password </h1>
      <TextField
        label="Email"
        sx={{ width: 300 }}
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />

      <Grid>

        <h4> What is the name of your pet?</h4>
          <TextField
           label="Answer"
           sx={{ width: 500 }}
           value={safequestion}
           onChange={(e) => setsafequestion(e.target.value)}
          />

      </Grid>

      <Grid>

        <h4> Set New Password</h4>
        <TextField
           type="password"
           label="Password"
           sx={{ width: 600 }}
           value={password}
           onChange={(e) => setpassword(e.target.value)}
          />

      </Grid>
      <Grid item xs={12} sx={{ marginTop: '16px' }}>
       <LoadingButton type={isSubmitting} variant="contained" onClick={handleAnswerSubmit} sx={{ width: 300 }}>
        Submit
      </LoadingButton>   
      </Grid>
     
      <Grid item xs={12} sx={{ marginTop: '16px' }}>
            <Link to="/login"> Back </Link>
          </Grid>
    </Box>
    </Container>

    </FormikProvider>


  );
  }
  


export default ForgotPassword;
