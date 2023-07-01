import { createSlice } from "@reduxjs/toolkit";

const initialState = { data: {} };

const userSlice = createSlice({
    name: "workspace",
    initialState,
    reducers: {
        setWorkspace: (state, action) => {
            state.data = action.payload;
        },
    },
});

export const { setProject } = userSlice.actions;

export default userSlice.reducer;
