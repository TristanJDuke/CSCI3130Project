import React, {useRef} from "react";
import { Container, Typography, Button, TextField, Grid, Paper } from '@mui/material';
import {Form, FormikProvider, useFormik} from "formik";
import { useNavigate, useParams } from "react-router-dom";
import Workspaces from "./Workspaces";
import { useState } from "react";


function InviteMembersForm(props){


    const emailRef = useRef();
   const navigate  =  useNavigate ();
   const { workspaceId } = useParams();
   const [email, setEmail] = useState('');

    function InviteMembershandler(event){
         event.preventDefault();

        //  const email = emailRef.current.value;
        // const user = {email};

        console.log("reached")
        
         fetch(`http://localhost:9001/project/${workspaceId}`,{
            method: 'PATCH',
            body: JSON.stringify({email}),
            headers: {
                'Content-Type': 'application/json'
            }
        }).then(()=> navigate('/workspaces'));
    }


    const formik = useFormik({
        initialValues: {
            email:''
        },

        // onSubmit: async (values) => {
        //     const { email } = values;
        //     console.log(values);


        },
    // });
    );

       
    const { errors, touched, getFieldProps , isSubmitting} = formik;
    
    return(
        <Container>

            <FormikProvider value={formik}>
        <Typography variant="h5" sx={{ mt: 4 }}>
               Enter Invitees Email Address
        </Typography>

            <Grid container spacing={2} alignItems="center">
                <Grid item xs={9}>
            
                    <TextField
                            fullWidth
                            label="Email"
                            {...getFieldProps("email")}
                            error={Boolean(touched.email && errors.email)}
                            helperText={touched.email && errors.email}
                            value={email}

                        />
                </Grid>
                <Grid item xs={3}>
                    <Button variant="contained" type= 'isSubmitting' onClick={InviteMembershandler} >
                        Invite
                    </Button>
                </Grid>
            </Grid>

            </FormikProvider>

        </Container>


        
    );
}
export default InviteMembersForm;