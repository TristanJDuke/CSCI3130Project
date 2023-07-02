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

    const handleDeleteWorkspace = (index) => {
        const updatedWorkspaces = [...workspaces];
        updatedWorkspaces.splice(index, 1);
        setWorkspaces(updatedWorkspaces);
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

                <Grid item xs={3}>
                    <Button variant="contained" onClick={handleCreateWorkspace}>
                        workspace description
                    </Button>
                </Grid>
            </Grid>

            <Typography variant="h5" sx={{ mt: 4 }}>
                Workspaces
            </Typography>

            {workspaces.map((workspace, index) => (
                <div key={index}>
                    <Paper sx={{ p: 2, mt: 2 }}>
                        <Link to={`/workspace/${workspace}`} style={{ textDecoration: 'none' }}>
                            <Button variant="outlined" sx={{ textTransform: 'none' }}>
                                {workspace}
                            </Button>
                        </Link>
                        <Button variant="contained" color="error" onClick={() => handleDeleteWorkspace(index)}>
                            Delete
                        </Button>
                        <List>
                            {/* Add your list items here */}
                        </List>
                    </Paper>
                </div>
            ))}
        </Container>
    );
};

export default Workspaces;


