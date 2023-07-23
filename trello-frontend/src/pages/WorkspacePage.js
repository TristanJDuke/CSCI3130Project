import React, { useState } from 'react';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { Container, Typography, Button, TextField, Grid, Paper, MenuItem } from '@mui/material';
import { AppBar, Toolbar, IconButton } from '@mui/material';
import { ArrowBack, CoPresent, ContentCopy } from '@mui/icons-material';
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
    const [newTaskDueDates, setNewTaskDueDates] = useState({});
    const [taskIdCounter, setTaskIdCounter] = useState(0);
    const [filterOption, setFilterOption] = useState('all');
    const [members, setMembers] = useState([]);
    const [newMember, setNewMember] = useState('');

    const handleFilterChange = (event) => {
        setFilterOption(event.target.value);
      };

    const generateUniqueId = () => {
        setTaskIdCounter((prevCounter) => prevCounter + 1);
        return taskIdCounter + 1;
    };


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

  

      const handleAddNewMember = async (boardIndex, taskIndex) => {

        setMembers([...members, newMember]);
        if (newMember.trim() !== '') {
          const updatedBoards = [...boards];
          const taskId = updatedBoards[boardIndex].tasks[taskIndex].id;
          updatedBoards[boardIndex].tasks[taskIndex].members.push(newMember);
          setBoards(updatedBoards);
          setNewMember('');
          console.log("taskId:", taskId);
          console.log("boardId:", boardIndex);
         

          try {
            const response = await fetch('http://localhost:9001/task/member',{
              method: 'PUT',
              body: JSON.stringify({
                members: newMember
              }),
              headers: {
                   'Content-Type': 'application/json'
              }
              
            });
      
            
            if (response.ok) {    
                console.log('User added to task.');
              } else {
                console.error('Failed to add user');
              }
            } catch (error) {
              console.error('Failed to change status:', error);
            }     
    
        }
      };

    

    const handleCreateTask = async(boardIndex) => {
        if (newTaskTitles[boardIndex]?.trim() !== '') {
            const currentDate = new Date();
        
            const newTaskDueDate = newTaskDueDates[boardIndex]
            ? new Date(newTaskDueDates[boardIndex])
            : currentDate; 
        
            if (!newTaskDueDate || isNaN(newTaskDueDate.getTime())) {
            console.log('Invalid due date format');
            return;
            }

            const updatedBoards = [...boards];

            const newTask = {
            id: generateUniqueId(),
            title: newTaskTitles[boardIndex],
            status: 'todo',
            duedate: newTaskDueDates[boardIndex] || "", 
            members: [],
            };
            updatedBoards[boardIndex].tasks = [...updatedBoards[boardIndex].tasks, newTask];

            setNewTaskDueDates((prevDueDates) => ({
            ...prevDueDates,
            [boardIndex]: newTaskDueDates[boardIndex] || "", 
            }));

            if (!newTaskDueDates[boardIndex]) {
            setNewTaskDueDates((prevDueDates) => ({
                ...prevDueDates,
                [boardIndex]: "",
            }));
            }

            setBoards(updatedBoards);

            setNewTaskTitles((prevTitles) => ({ ...prevTitles, [boardIndex]: '' }));

            console.log(newTaskDueDates[boardIndex]);

            try {
                const createdateString = currentDate.toLocaleDateString('en-CA');
    
                const response = await fetch('http://localhost:9001/task/save',{
                  method: 'POST',
                  body: JSON.stringify({
                    "name": newTaskTitles[boardIndex],
                    "CreateDate" : createdateString,
                    "DueDate" : newTaskDueDates[boardIndex],
                    "status" : "Todo"
                  }),
                  headers: {
                       'Content-Type': 'application/json'
                  }
                  
                });
          
                
                if (response.ok) {    
                    console.log('Task save successfully.');
                  } else {
                    console.error('Failed to save task.');
                  }
                } catch (error) {
                  console.error('Failed to save task:', error);
                } 
        } 

    };

    
    const handleDeleteTask = (boardIndex, taskIndex) => {
        const updatedBoards = [...boards];
        updatedBoards[boardIndex].tasks.splice(taskIndex, 1);
        setBoards(updatedBoards);
    };
      
      

    const handleTaskDueDateChange = (event, boardIndex, taskIndex) => {
        const updatedBoards = [...boards];
        const { value } = event.target;
        setNewTaskDueDates((prevDueDates) => ({
          ...prevDueDates,
          [boardIndex]: value,
          [boardIndex + 1]: event.target.value,
        }));
        
        updatedBoards[boardIndex].tasks[taskIndex].duedate = newTaskDueDates[taskIndex];
        setBoards(updatedBoards);
        console.log(updatedBoards[boardIndex].tasks[taskIndex].duedate);
      };  



    const handleTaskStatusChange = async(event, boardIndex, taskIndex) => {
        const updatedBoards = [...boards];
        updatedBoards[boardIndex].tasks[taskIndex].status = event.target.value;
        setBoards(updatedBoards);

        const taskId = boards[boardIndex].tasks[taskIndex].id;
        const selectedStatus = event.target.value;

        try {
            const response = await fetch('http://localhost:9001/task/status',{
              method: 'PUT',
              body: JSON.stringify({
                "taskId" : taskId,
                "status" : selectedStatus
              }),
              headers: {
                   'Content-Type': 'application/json'
              }
              
            });
      
            
            if (response.ok) {    
                console.log('Task status change successfully.');
              } else {
                console.error('Failed to change status.');
              }
            } catch (error) {
              console.error('Failed to change status:', error);
            }     
    };
      

    ////////////////////////////////////////////////////////////////////////////////////////////////

    const getCurrentDate = () => {
        const today = new Date();
        const year = today.getFullYear();
        const month = String(today.getMonth() + 1).padStart(2, '0');
        const day = String(today.getDate()).padStart(2, '0');
        return `${year}-${month}-${day}`;
      };


      const handleSearch = () => {
        const filteredTasks = boards.flatMap((board) =>
          board.tasks.filter((task) =>
            task.title.toLowerCase().includes(searchKeyword.toLowerCase())
          )
        );
      
        const currentDate = new Date()

      
        let filteredTasksByDueDate = [];
        if (filterOption === 'dueToday') {
          filteredTasksByDueDate = filteredTasks.filter((task) => {
            const dueDate = new Date(task.duedate);
            const dateString = dueDate.toLocaleDateString('en-CA');
            console.log(dateString);
            return isSameDate(dueDate, currentDate);
          });
        } else if (filterOption === 'dueThisWeek') {
          const nextWeek = new Date();
          nextWeek.setDate(currentDate.getDate() + 8);
      
          filteredTasksByDueDate = filteredTasks.filter((task) => {
            const dueDate = new Date(task.duedate);
            return inweek(dueDate, currentDate, nextWeek);
          });
        } else if (filterOption === 'overdue') {
          filteredTasksByDueDate = filteredTasks.filter((task) => {
            const dueDate = new Date(task.duedate)
            return overdue(dueDate, currentDate);
          });
        } else {
          filteredTasksByDueDate = filteredTasks;
        }
      
        setSearchResults(filteredTasksByDueDate);
      
        const filteredBoards = boards.map((board) => ({
          ...board,
          tasks: board.tasks.filter((task) =>
            filteredTasksByDueDate.some((filteredTask) => filteredTask.id === task.id)
          ),
        }));
      
        setFilteredBoards(filteredBoards);
        setShowBoardsPage(false);
      };
      
      function isSameDate(date1, date2) {
        return (
            date1.getFullYear === date2.getFullYear &&
            date1.getMonth() === date2.getMonth() &&
            date1.getDate() + 1  === date2.getDate()
        );
      }

      function inweek(date1, date2, date3) {
        return (
            date1.getFullYear === date2.getFullYear &&
            date1.getMonth() === date2.getMonth() &&
            date1.getDate() >= date2.getDate() && date1.getDate() <= date3.getDate()
        );
      }

      function overdue(date1, date2) {
        return (
            date1.getFullYear < date2.getFullYear ||
            date1.getMonth() < date2.getMonth() ||
            date1.getDate() <= date2.getDate() && date1.getMonth() === date2.getMonth() && date1.getFullYear === date2.getFullYear
        );
      }
      
      
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////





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
                                            <div style={{ display: 'flex', alignItems: 'center' }}>
                                                <label style={{ marginRight: '0.5rem' }}>Due Date:</label>
                                                <TextField
                                                fullWidth
                                                type="date"
                                                onChange={(event) => handleTaskDueDateChange(event, index, taskIndex)}
                                                value={newTaskDueDates[taskIndex] || getCurrentDate()}
                                                />
                                            </div>
                                            </Grid>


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

                                                <TextField
                                                        fullWidth
                                                        label="New Member Email"
                                                        value={newMember}
                                                        onChange={(e) => setNewMember(e.target.value)}
                                                    />

                                                </Grid>

                                            <Grid item xs={12}>
                                             <Grid container spacing={1}>
                                                <Grid item>
                                                        <Button variant="contained" onClick={()=>handleAddNewMember(index, taskIndex)} fullWidth>
                                                            Add Member
                                                        </Button>
                                                   </Grid>
                                                    <Grid item >
                                                    <Button
                                                        variant="contained"
                                                        fullWidth
                                                        onClick={() => handleDeleteTask(index, taskIndex)}
                                                    >
                                                        Delete Task
                                                    </Button>
                                                    </Grid>
                                                  </Grid>

                                                  <Typography variant="h5" sx={{ mt: 4 }}>
                                                    Workspace Members
                                                    </Typography>
                                                    <Grid container spacing={2} sx={{ mt: 2 }}>
                                                    {members.map((newMember, index) => (
                                                        <Grid item key={index} xs={12}>
                                                        <Typography variant="body2">
                                                            {newMember}
                                                        </Typography>
                                                        </Grid>
                                                    ))}
                                                    </Grid>

                                                  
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
                    searchKeyword={searchKeyword}
                    setSearchKeyword={setSearchKeyword}
                    handleSearch={handleSearch}
                    filterOption={filterOption}
                    handleFilterChange={handleFilterChange}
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