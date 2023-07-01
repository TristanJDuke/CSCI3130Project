import { createSlice } from "@reduxjs/toolkit";

const initialState = { authenticate: null }; // 将 data 改为 authenticate

const userSlice = createSlice({
  name: "user",
  initialState,
  reducers: {
    setUser: (state, action) => {
      state.authenticate = action.payload;
    },
  },
});

export const { setUser } = userSlice.actions;

export default userSlice.reducer;
