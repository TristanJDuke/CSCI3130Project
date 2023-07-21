import React from 'react';
import { Button, Grid, TextField } from '@mui/material';

const TaskFilter = ({ handleFilterChange, handleSearch, searchKeyword, setSearchKeyword }) => {
  return (
    <>
      <Grid container spacing={2} alignItems="center">
        <Grid item xs={4}>
          <Button variant="contained" fullWidth onClick={() => handleFilterChange('dueToday')}>
            Due Today
          </Button>
        </Grid>
        <Grid item xs={4}>
          <Button variant="contained" fullWidth onClick={() => handleFilterChange('dueThisWeek')}>
            Due in this Week
          </Button>
        </Grid>
        <Grid item xs={4}>
          <Button variant="contained" fullWidth onClick={() => handleFilterChange('overdue')}>
            Overdue
          </Button>
        </Grid>
      </Grid>
      <TextField
        fullWidth
        label="Search Keyword"
        value={searchKeyword}
        onChange={(e) => setSearchKeyword(e.target.value)}
        sx={{ mt: 2 }}
      />
      <Button variant="contained" onClick={handleSearch} sx={{ mt: 2 }}>
        Search
      </Button>
    </>
  );
};

export default TaskFilter;