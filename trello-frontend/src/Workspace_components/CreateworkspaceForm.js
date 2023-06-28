import { Button, TextField, Typography } from '@mui/material';
import React, { useRef } from 'react';

function CreateworkspaceForm(props) {
    const titleRef = useRef();
    const descriptionRef = useRef();
    let userIdVal = localStorage.getItem("userID");

    function createworkspaceHandler(event) {
        event.preventDefault();
        const title = titleRef.current.value;
        const description = descriptionRef.current.value;

        const workspace = {title, description, userIdVal};

        props.createworkspace(workspace);
    };

    return (
        <section style={{ marginTop: '32px' ,display: 'flex', justifyContent: 'center', alignItems: 'center', flexDirection: 'column', gap: '16px' }}>
            <Typography variant='h4' component='h4' >Let's Build a Workspace</Typography>
        
            <form onSubmit={createworkspaceHandler}>
                <TextField
                    id='spaceName'
                    placeholder='Workspace Name'
                    variant='outlined'
                    required
                    
                    margin='dense'
                    inputRef={titleRef} />
                   
                <TextField
                    id='spaceDesp'
                    placeholder='Workspace Description'
                    variant='outlined'
                    multiline
                    rows={4}
                    required
                    fullWidth
                    margin='dense'
                    inputRef={descriptionRef} />

                <Button type='submit' variant='contained' color='primary' sx={{ marginTop: '16px' }}>
                    Continue
                </Button>
            </form>
        </section>
    );
}

export default CreateworkspaceForm;