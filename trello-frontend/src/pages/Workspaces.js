import React, { useState } from 'react';
import { Container, Typography, Button, TextField, Grid, Paper, List, ListItem, ListItemText } from '@mui/material';

import { Link } from 'react-router-dom';

const Workspaces = () => {
  const [workspaces, setWorkspaces] = useState([]);
  const [newWorkspaceName, setNewWorkspaceName] = useState('');
  const [newWorkspaceDescription, setNewWorkspaceDescription] = useState('');
  const [Id, setId] = useState(1);


  const handleWorkspaceNameChange = (event) => {
    setNewWorkspaceName(event.target.value);
  };

  const handleWorkspaceDescriptionChange = (event) => {
    setNewWorkspaceDescription(event.target.value);
  };

  const handleCreateWorkspace = async () => {
    if (newWorkspaceName.trim() !== '') {
      setWorkspaces([...workspaces, { id: Id, name: newWorkspaceName, description: newWorkspaceDescription }]);
      setNewWorkspaceName('');
      setNewWorkspaceDescription('');

      try {
        const response = await fetch('http://localhost:9001/project/save', {
          method: 'POST',
          body: JSON.stringify({
            projectName: newWorkspaceName,
            projectDescription: newWorkspaceDescription,
          }),
          headers: {
            'Content-Type': 'application/json',
          },
        });

        if (response.ok) {    
          console.log('Workspace created successfully.');
        } else {
          console.error('Failed to create workspace.');
        }
      } catch (error) {
        console.error('Failed to create workspace:', error);
      }
    }
    setId(Id + 1);
  };

  const handleDeleteWorkspace = async (id) => {
    try {
      const response = await fetch(`http://localhost:9001/project/delete/${id}`, {
        method: 'DELETE',
      });
  
      if (response.ok) {
        const updatedWorkspaces = workspaces.filter((workspace) => workspace.id !== id);
        setWorkspaces(updatedWorkspaces);
        console.log('Workspace deleted successfully.');
      } else {
        console.error('Failed to delete workspace.');
      }
    } catch (error) {
      console.error('Failed to delete workspace:', error);
    }
  };
  

//   const handleDeleteWorkspace = (index) => {
//     const updatedWorkspaces = [...workspaces];
//     updatedWorkspaces.splice(index, 1);
//     setWorkspaces(updatedWorkspaces);
//   };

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
        <Grid item xs={9}>
          <TextField
            fullWidth
            label="Workspace Description"
            value={newWorkspaceDescription}
            onChange={handleWorkspaceDescriptionChange}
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

      {workspaces.map((workspace, id) => (
        <div key={id}>
          <Paper sx={{ p: 2, mt: 2 }}>
            <Link to={`/workspace/${workspace.name}`} style={{ textDecoration: 'none' }}>
              <Button variant="outlined" sx={{ textTransform: 'none' }}>
                {workspace.name}
              </Button>
            </Link>
            <Button variant="contained" color="error" onClick={() => handleDeleteWorkspace(workspace.id)}>
              Delete
            </Button>
            <List>
              {/* Add your list items here */}
              <ListItem>
                <ListItemText primary={workspace.description} />
              </ListItem>
            </List>
          </Paper>
        </div>
      ))}
    </Container>
  );
};

export default Workspaces;