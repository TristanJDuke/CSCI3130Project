import { Container, Typography, Button, TextField, Grid, Paper, List, ListItem, ListItemText } from '@mui/material';
import { Link, useNavigate } from 'react-router-dom';
import axios from 'axios';
import React, { useState, useEffect, useContext } from 'react';
import { WorkspacesContext, WorkspacesProvider } from '../components/WorkspacesContext';

const Workspaces = ({ userId }) => {
    const [newWorkspaceName, setNewWorkspaceName] = useState('');
    const [newWorkspaceDescription, setNewWorkspaceDescription] = useState('');
    const { workspaces, setWorkspaces } = useContext(WorkspacesContext);

    useEffect(() => {
        fetchUserWorkspaces(userId);
    }, [userId]);

    const fetchUserWorkspaces = (userId) => {
        axios.get(`http://localhost:9001/user/${userId}/workspaces`)
            .then(response => {
                const workspaces = response.data;
                setWorkspaces(workspaces);
            })
            .catch(error => {
                console.error(error);
            });
    };

    const handleWorkspaceNameChange = (event) => {
        setNewWorkspaceName(event.target.value);
    };

    const handleWorkspaceDescriptionChange = (event) => {
        setNewWorkspaceDescription(event.target.value);
    };

    const handleCreateWorkspace = () => {
        if (newWorkspaceName.trim() !== '') {
            const projectData = {
                projectName: newWorkspaceName,
                projectDescription: newWorkspaceDescription,
                users: [],
                boards: [],
            };

            axios
                .post('http://localhost:9001/project/save', projectData)
                .then(response => {
                    console.log(response.data);
                    const workspaceId = response.data.workspaceId;

                    // Update the workspaces state correctly by including the new workspace object
                    setWorkspaces(prevWorkspaces => [
                        ...prevWorkspaces,
                        {
                            id: workspaceId,
                            name: newWorkspaceName,
                            description: newWorkspaceDescription,
                            users: [],
                            boards: [],
                        },
                    ]);

                    // Clear the input fields
                    setNewWorkspaceName('');
                    setNewWorkspaceDescription('');
                })
                .catch(error => {
                    // Handle errors if any
                    console.error(error);
                });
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
                <Link key={index} to={`/workspace/${workspace.id}`} style={{ textDecoration: 'none' }}>
                    <Paper sx={{ p: 2, mt: 2 }}>
                        <Button variant="outlined" sx={{ textTransform: 'none' }}>
                            {workspace.name}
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

const WorkspacesPage = ({ userId }) => (
    <WorkspacesProvider>
        <Workspaces userId={userId} />
    </WorkspacesProvider>
);

export default WorkspacesPage;

