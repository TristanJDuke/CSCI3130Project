import React, {useRef} from "react";
import { Container, Typography, Button, TextField, Grid, Paper } from '@mui/material';
import {Form, FormikProvider, useFormik} from "formik";
import { useNavigate } from "react-router-dom";

function InviteMembersForm(props){
    const emailRef = useRef();
   


    function InviteMembershandler(event){
        // event.preventDefault();

        // const email = emailRef.current.value;
        // const user = {email};
        // props.InviteMembers(user);
    }


    const formik = useFormik({
        initialValues: {
            email:''
        },

        onSubmit: async (values) => {
            const { email } = values;
            console.log(values);


        },
    });

       
    const { errors, touched, isSubmitting, handleSubmit, getFieldProps } = formik;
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

                        />
                </Grid>
                <Grid item xs={3}>
                    <Button variant="contained" type= 'submit' onChange={InviteMembershandler} >
                        Invite
                    </Button>
                </Grid>
            </Grid>

            </FormikProvider>

        </Container>


        
    );
}
export default InviteMembersForm;