import React from 'react';
import { useNavigate } from 'react-router-dom';
import CreateworkspaceForm from '../Workspace_components/CreateworkspaceForm';

function CreateworkspacePage() {

    

   const history = useNavigate();

    function createworkspaceHandler(workspace) {
        fetch('http://localhost:3000/workspace/create',{
            method: 'POST',
            body: JSON.stringify(workspace),
            headers: {
                'Content-Type': 'application/json'
            }
        })
        .then(response => response.json())
        .then(()=> history.replace('/workspace'));
    }

    return (
        <CreateworkspaceForm createworkspace={createworkspaceHandler} />
    );
};

export default CreateworkspacePage;