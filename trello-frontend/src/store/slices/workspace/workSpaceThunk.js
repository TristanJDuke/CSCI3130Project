import { createAsyncThunk } from "@reduxjs/toolkit";
import httpClient from "../../../lib/httpClient";

export const authenticateUser = createAsyncThunk(
    "user/auth",
    async ({ workspacedesc, workspacename }) => {
        let user = null;
        try {
            user = await httpClient.post("/project/save", { workspacedesc, workspacename });
        } catch (e) {
            console.error(e);
        }
        console.log(user);
        return user;
    }
);
