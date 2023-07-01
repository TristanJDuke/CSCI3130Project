import React, { useState } from 'react';
import { Box, Button, Grid, TextField } from "@mui/material";
import { Link, useNavigate } from 'react-router-dom';

function ForgotPassword() {
  const [username, setUsername] = useState('');
  const [question, setQuestion] = useState('');
  const [answer, setAnswer] = useState('');
  const [error, setError] = useState('');
  const navigate = useNavigate();

  // const handleUsernameSubmit = async () => {

    /** we only have one safe question and it same for all we should call the answer and check tfor that answer */
  //   try {
  //     // Call the backend API to retrieve the security question based on the username
  //       const response = await fetch(`http://localhost:9001/users/get_safequestion/${username}`, {
  //       method: 'GET',
  //       body: JSON.stringify({ username }),
  //       headers: {
  //         'Content-Type': 'application/json',
  //       },
  //     });
  //     const data = await response.json();
  //     if (data.question) {
  //       setQuestion(data.question);
  //     } else {
  //       setError('Security question not found for the given username.');
  //     }
  //   } catch (error) {
  //     setError('Failed to retrieve security question.');
  //   }
  // };

  const handleAnswerSubmit = async () => {
    try {

      console.log("reached")
      // Call the backend API to validate the user's answer
      const response = await fetch(`http://localhost:9001/users/get_safequestion`, {
        method: 'GET',
        body: JSON.stringify({ username }),
        headers: {
          'Content-Type': 'application/json',
        },
      });
      const data = await response.json();
      if (data.success) {
        // Answer is correct, navigate to the home page
        navigate('/home');
      } else {
        setError('Incorrect answer. Please try again.');
      }
    } catch (error) {
      setError('Failed to validate answer.');
    }
  };

  return (
    <Box textAlign="center">
        <h1> Forgot Password </h1>
      <TextField
        label="Username"
        sx={{ width: 300 }}
        value={username}
        onChange={(e) => setUsername(e.target.value)}
      />
      <Grid item xs={12} sx={{ marginTop: '16px' }}>
       <Button variant="contained" onClick={handleAnswerSubmit} sx={{ width: 300 }}>
        Continue
      </Button>
          </Grid>
      
      {question && (
        <>
          <p>{question}</p>
          <TextField
            label="Answer"
            value={answer}
            onChange={(e) => setAnswer(e.target.value)}
          />
          <Button variant="contained" onClick={handleAnswerSubmit}>
            Submit
          </Button>
        </>
      )}
      {error && <p>{error}</p>}
      <Grid item xs={12} sx={{ marginTop: '16px' }}>
            <Link to="/login"> Back </Link>
          </Grid>
    </Box>
  );
}


export default ForgotPassword;
