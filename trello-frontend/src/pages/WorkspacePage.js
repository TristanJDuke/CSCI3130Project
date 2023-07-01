import React, { useState } from 'react';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { Container, Typography, Button, TextField, Grid, Paper } from '@mui/material';
import { AppBar, Toolbar, IconButton } from '@mui/material';
import { ArrowBack } from '@mui/icons-material';

const WorkspacePage = () => {
    const [workspaces, setWorkspaces] = useState([]);
    const { workspaceId } = useParams();
    const [boards, setBoards, deleteBoards] = useState([]);
    const [newBoardTitle, setNewBoardTitle] = useState('');
    const [newTaskTitles, setNewTaskTitles] = useState({});

    const handleBoardTitleChange = (event) => {
        setNewBoardTitle(event.target.value);
    };

    const handleTaskTitleChange = (event, boardIndex) => {
        setNewTaskTitles((prevTitles) => ({ ...prevTitles, [boardIndex]: event.target.value }));
    };

    const handleCreateBoard = () => {
        if (newBoardTitle.trim() !== '') {
            setBoards([...boards, { title: newBoardTitle, tasks: [] }]);
            setNewBoardTitle('');

            
        }
    };


    const handleDeleteBoard = () => {
        if (newBoardTitle.trim() !== '') {
            deleteBoards([...boards, { title: newBoardTitle, tasks: [] }]);
            setNewBoardTitle('');
        }
    };
    const handleCreateTask = (boardIndex) => {
        if (newTaskTitles[boardIndex]?.trim() !== '') {
            const updatedBoards = [...boards];
            updatedBoards[boardIndex].tasks = [
                ...updatedBoards[boardIndex].tasks,
                { title: newTaskTitles[boardIndex] },
            ];
            setBoards(updatedBoards);
            setNewTaskTitles((prevTitles) => ({ ...prevTitles, [boardIndex]: '' }));
        }
    };

    return (
        <Container>
            <AppBar position="static">
                <Toolbar>
                    <IconButton edge="start" color="inherit" aria-label="back" component={Link} to="/workspaces">
                        <ArrowBack />
                    </IconButton>
                    <Typography variant="h6">back</Typography>
                </Toolbar>
            </AppBar>
            <Typography variant="h4">Workspace: {workspaceId}</Typography>

            <Grid item xs={3}>
                <Link to={`/workspace/${workspaceId}/invite`}>
                    <Button variant="contained">
                        Invite Members to workspace
                    </Button>
                </Link>
            </Grid>


            <Typography variant="h5" sx={{ mt: 4 }}>
                Create New Board
            </Typography>

            <Grid container spacing={2} alignItems="center">
                <Grid item xs={9}>
                    <TextField fullWidth label="Board Title" value={newBoardTitle} onChange={handleBoardTitleChange} />
                </Grid>
                <Grid item xs={3}>
                    <Button variant="contained" onClick={handleCreateBoard}>
                        Create Board
                    </Button>
                </Grid>
            </Grid>

            <Typography variant="h5" sx={{ mt: 4 }}>
                Boards
            </Typography>

            <Grid container spacing={2} sx={{ mt: 2 }}>
                {boards.map((board, index) => (
                    <Grid item key={index} xs={12} md={6} lg={4}>
                        <Paper sx={{ p: 2 }}>
                            <Typography variant="h6">{board.title}</Typography>
                            <Typography variant="body2" sx={{ mt: 2 }}>
                                Tasks:
                            </Typography>
                            {board.tasks.map((task, taskIndex) => (
                                <Paper key={taskIndex} variant="outlined" sx={{ p: 2, mt: 2 }}>
                                    <Typography>{task.title}</Typography>
                                </Paper>
                            ))}
                            <Grid container spacing={2} alignItems="center" sx={{ mt: 2 }}>
                                <Grid item xs={10}>
                                    <TextField
                                        fullWidth
                                        label="Task Title"
                                        value={newTaskTitles[index] || ''}
                                        onChange={(event) => handleTaskTitleChange(event, index)}
                                    />
                                </Grid>
                                <Grid item xs={2}>
                                    <Button variant="contained" onClick={() => handleCreateTask(index)}>
                                        Add Task
                                    </Button>
                                </Grid>
                                <Grid item xs={2}>
                                    <Button variant="contained" onClick={() => handleDeleteBoard(index)}>
                                        Delete Board
                                    </Button>
                                </Grid>
                            </Grid>
                        </Paper>
                    </Grid>
                ))}
            </Grid>
        </Container>
    );
};

export default WorkspacePage;
