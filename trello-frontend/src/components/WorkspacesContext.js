import React, { useState, createContext } from 'react';

export const WorkspacesContext = createContext();

export const WorkspacesProvider = ({ children }) => {
    const [workspaces, setWorkspaces] = useState([]);

    return (
        <WorkspacesContext.Provider value={{ workspaces, setWorkspaces }}>
            {children}
        </WorkspacesContext.Provider>
    );
};
