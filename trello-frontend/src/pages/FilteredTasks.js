import React from 'react';
import { Paper, Typography, Grid, TextField, Button, MenuItem } from '@mui/material';

const FilteredTasks = ({ searchKeyword, setSearchKeyword, handleSearch, filterOption, handleFilterChange, filteredBoards, handleGoBack, handleDeleteTask, handleTaskStatusChange }) => {
    return (
        <>
            <Button variant="contained" onClick={handleGoBack}>
                Go Back
            </Button>
            <Typography variant="h5" sx={{ mt: 4 }}>
                Filtered Tasks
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

                <Grid container spacing={2} alignItems="center" sx={{ mt: 2 }}>
                <Grid item xs={12}>
                    <TextField
                    select
                    fullWidth
                    label="Filter Tasks"
                    value={filterOption}
                    onChange={handleFilterChange}
                    >
                    <MenuItem value="all">All</MenuItem>
                    <MenuItem value="dueToday">Due Today</MenuItem>
                    <MenuItem value="dueThisWeek">Due in this Week</MenuItem>
                    <MenuItem value="overdue">Overdue</MenuItem>
                    </TextField>
                </Grid>
                </Grid>



            <Grid container spacing={2} sx={{ mt: 2 }}>
                {filteredBoards.map((board, index) => (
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
                        </Paper>
                    </Grid>
                ))}
            </Grid>
        </>
    );
};

export default FilteredTasks;
