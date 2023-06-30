import React, { useState } from 'react';
import { Container, Typography, Button, TextField, Grid, Paper, List, ListItem, ListItemText } from '@mui/material';
import { Link } from 'react-router-dom';

const Workspaces = () => {
    const [workspaces, setWorkspaces] = useState([]);
    const [newWorkspaceName, setNewWorkspaceName] = useState('');

    const handleWorkspaceNameChange = (event) => {
        setNewWorkspaceName(event.target.value);
    };

    const handleCreateWorkspace = () => {
        if (newWorkspaceName.trim() !== '') {
            setWorkspaces([...workspaces, newWorkspaceName]);
            setNewWorkspaceName('');
        }
    };

    return (
        <Container>
            <Typography variant="h4">Workspaces</Typography>

            <Typography variant="h5" sx={{ mt: 4 }}>
                Create New Workspace
            </Typography>

            <Grid container spacing={2} alignItems="center">
                <Grid item xs={9}>
                    <TextField
                        fullWidth
                        label="Workspace Name"
                        value={newWorkspaceName}
                        onChange={handleWorkspaceNameChange}
                    />
                </Grid>
                <Grid item xs={3}>
                    <Button variant="contained" onClick={handleCreateWorkspace}>
                        Create Workspace
                    </Button>
                </Grid>
            </Grid>

            <Typography variant="h5" sx={{ mt: 4 }}>
                Workspaces
            </Typography>

            {workspaces.map((workspace, index) => (
                <Link key={index} to={`/workspace/${workspace}`} style={{ textDecoration: 'none' }}>
                    <Paper sx={{ p: 2, mt: 2 }}>
                        <Button variant="outlined" sx={{ textTransform: 'none' }}>
                            {workspace}
                        </Button>
                        <List>
                            {/* Add your list items here */}
                        </List>
                    </Paper>
                </Link>
            ))}
        </Container>
    );
};

export default Workspaces;