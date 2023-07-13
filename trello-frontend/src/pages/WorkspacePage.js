import React, { useState } from 'react';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { Container, Typography, Button, TextField, Grid, Paper, MenuItem } from '@mui/material';
import { AppBar, Toolbar, IconButton } from '@mui/material';
import { ArrowBack } from '@mui/icons-material';
import FilteredTasks from './FilteredTasks';

const WorkspacePage = () => {
    const [workspaces, setWorkspaces] = useState([]);
    const { workspaceId } = useParams();
    const [boards, setBoards] = useState([]);
    const [newBoardTitle, setNewBoardTitle] = useState('');
    const [newTaskTitles, setNewTaskTitles] = useState({});
    const [Taskstatus, setTaskstatus] = useState({});
    const [searchKeyword, setSearchKeyword] = useState('');
    const [searchResults, setSearchResults] = useState([]);
    const [filteredBoards, setFilteredBoards] = useState([]);
    const [showBoardsPage, setShowBoardsPage] = useState(true);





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

    const handleDeleteBoard = (boardIndex) => {
        const updatedBoards = [...boards];
        updatedBoards.splice(boardIndex, 1);
        setBoards(updatedBoards);
    };

    const handleCreateTask = (boardIndex) => {
        if (newTaskTitles[boardIndex]?.trim() !== '') {
            const updatedBoards = [...boards];
            updatedBoards[boardIndex].tasks = [
                ...updatedBoards[boardIndex].tasks,
                { title: newTaskTitles[boardIndex], status: 'todo'},
            ];
            setBoards(updatedBoards);
            setNewTaskTitles((prevTitles) => ({ ...prevTitles, [boardIndex]: '' }));
        }
    };
    
    const handleDeleteTask = (boardIndex, taskIndex) => {
        const updatedBoards = [...boards];
        updatedBoards[boardIndex].tasks.splice(taskIndex, 1);
        setBoards(updatedBoards);
    };
      
      
    const handleTaskStatusChange = (event, boardIndex, taskIndex) => {
        const updatedBoards = [...boards];
        updatedBoards[boardIndex].tasks[taskIndex].status = event.target.value;
        setBoards(updatedBoards);
    };
      
    const handleSearch = () => {
        const filteredTasks = boards.flatMap((board) =>
          board.tasks.filter((task) =>
            task.title.toLowerCase().includes(searchKeyword.toLowerCase())
          )
        );
      
        const filteredBoards = boards.map((board) => ({
          ...board,
          tasks: board.tasks.filter((task) =>
            task.title.toLowerCase().includes(searchKeyword.toLowerCase())
          ),
        }));
      
        setSearchResults(filteredTasks);
        setFilteredBoards(filteredBoards);
        setShowBoardsPage(false);
      };
      
      const handleGoBack = () => {
        setShowBoardsPage(true);
    };

    return (
        <Container>
            <AppBar position="static">
                <Toolbar>
                    <IconButton edge="start" color="inherit" aria-label="back" component={Link} to="/workspaces">
                        <ArrowBack />
                    </IconButton>
                    <Typography variant="h6">Back</Typography>
                </Toolbar>
            </AppBar>
            <Typography variant="h4">Workspace: {workspaceId}</Typography>

            {showBoardsPage ? (
                <>
                    <Grid item xs={3}>
                        <Link to={`/workspace/${workspaceId}/invite`}>
                            <Button variant="contained">Invite Members to workspace</Button>
                        </Link>
                    </Grid>

                    <Typography variant="h5" sx={{ mt: 4 }}>
                        Create New Board
                    </Typography>

                    <Grid container spacing={2} alignItems="center">
                        <Grid item xs={9}>
                            <TextField
                                fullWidth
                                label="Board Title"
                                value={newBoardTitle}
                                onChange={handleBoardTitleChange}
                            />
                        </Grid>
                        <Grid item xs={3}>
                            <Button variant="contained" onClick={handleCreateBoard}>
                                Create Board
                            </Button>
                        </Grid>
                    </Grid>

                    <Typography variant="h5" sx={{ mt: 4 }}>
                        Search Tasks
                    </Typography>

                    <Grid container spacing={2} alignItems="center">
                        <Grid item xs={9}>
                            <TextField
                                fullWidth
                                label="Search Keyword"
                                value={searchKeyword}
                                onChange={(e) => setSearchKeyword(e.target.value)}
                            />
                        </Grid>
                        <Grid item xs={3}>
                            <Button variant="contained" onClick={handleSearch}>
                                Search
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
                                            <Typography align="center">{task.title}</Typography>
                                            <Grid container spacing={2} alignItems="center" sx={{ mt: 2 }}>
                                                <Grid item xs={12}>
                                                    <TextField
                                                        select
                                                        fullWidth
                                                        label="Task Status"
                                                        value={task.status}
                                                        onChange={(event) =>
                                                            handleTaskStatusChange(event, index, taskIndex)
                                                        }
                                                        sx={{ mb: 2 }}
                                                    >
                                                        <MenuItem value="todo" sx={{ p: 1 }}>
                                                            <Typography variant="body2">Todo</Typography>
                                                        </MenuItem>
                                                        <MenuItem value="doing" sx={{ p: 1 }}>
                                                            <Typography variant="body2">Doing</Typography>
                                                        </MenuItem>
                                                        <MenuItem value="done" sx={{ p: 1 }}>
                                                            <Typography variant="body2">Done</Typography>
                                                        </MenuItem>
                                                    </TextField>
                                                </Grid>
                                                <Grid item xs={12}>
                                                    <Button
                                                        variant="contained"
                                                        fullWidth
                                                        onClick={() => handleDeleteTask(index, taskIndex)}
                                                    >
                                                        Delete Task
                                                    </Button>
                                                </Grid>
                                            </Grid>
                                        </Paper>
                                    ))}

                                    <Grid container spacing={2} alignItems="center" sx={{ mt: 2 }}>
                                        <Grid item xs={12}>
                                            <TextField
                                                fullWidth
                                                label="Task Title"
                                                value={newTaskTitles[index] || ''}
                                                onChange={(event) => handleTaskTitleChange(event, index)}
                                            />
                                        </Grid>
                                        <Grid item xs={12}>
                                            <Grid container spacing={1}>
                                                <Grid item>
                                                    <Button variant="contained" onClick={() => handleCreateTask(index)}>
                                                        Add Task
                                                    </Button>
                                                </Grid>
                                                <Grid item>
                                                    <Button variant="contained" onClick={() => handleDeleteBoard(index)}>
                                                        Delete Board
                                                    </Button>
                                                </Grid>
                                            </Grid>
                                        </Grid>
                                    </Grid>
                                </Paper>
                            </Grid>
                        ))}
                    </Grid>
                </>
            ) : (


                <FilteredTasks
                    filteredBoards={filteredBoards}
                    handleGoBack={handleGoBack}
                    handleDeleteTask={handleDeleteTask}
                    handleTaskStatusChange={handleTaskStatusChange}
                />

                
            )}
        </Container>
    );
};

export default WorkspacePage;