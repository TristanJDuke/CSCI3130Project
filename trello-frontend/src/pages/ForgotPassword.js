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
  const [question, setQuestion] = useState('');
  const [answer, setAnswer] = useState('');
  const [newPass, setnewPass]= useState('');
  const [error, setError] = useState('');
  const navigate = useNavigate();
  const [showPassword, setShowPassword] = useState(false);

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
        passwordConfirmation: Yup.string().oneOf(
            [Yup.ref("password"), null],
            "Passwords must match"),
        safequestion: Yup.string()
            .required("securityAnswer is required"),
  });


  const formik = useFormik({
    initialValues: {
        email: '',
        Newpassword: '',
        safequestion: '',
    },
    validationSchema: RegisterSchema,
    onSubmit: async (values) => {
        const {email, password, safequestion} = values;
        console.log(values);

      }

    });

  // const handleUsernameSubmit = async () => {

    /** we only have one safe question and it same for all we should call the answer and check tfor that answer */
  //   try {
  //     // Call the backend API to retrieve the security question based on the username
  //       const response = await fetch(`http://localhost:9001/users/get_safequestion/${username}`, {
  //       method: 'GET',
  //       body: JSON.stringify({ username }),
  //       headers: {
  //         'Content-Type': 'application/json',
  //       },
  //     });
  //     const data = await response.json();
  //     if (data.question) {
  //       setQuestion(data.question);
  //     } else {
  //       setError('Security question not found for the given username.');
  //     }
  //   } catch (error) {
  //     setError('Failed to retrieve security question.');
  //   }
  // };

  const handleAnswerSubmit = async () => {
    try {

      console.log("reached")
      // Call the backend API to validate the user's answer
      const response = await fetch('http://localhost:9001/users/forgot',{
        method: 'PUT',
        body: JSON.stringify({email,answer,newPass}),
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
        label="Username"
        sx={{ width: 300 }}
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />

      <Grid>

        <h4> What is the name of your pet?</h4>
          <TextField
              fullWidth
              label="Answer"
              {...getFieldProps("Security Answer"
              )}
              error={Boolean(touched.safequestion && errors.safequestion)}
              helperText={touched.safequestion && errors.safequestion}
          />

      </Grid>

      <Grid>

        <h4> Set New Password</h4>
        <TextField
         fullWidth
         type="password"
         label="Password"
         {...getFieldProps("newpassword")}

        
         error={Boolean(touched.password && errors.password)}
         helperText={touched.password && errors.password}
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
