package com.csci3130.trellobackend.project.service;

import com.csci3130.trellobackend.project.model.ProjectModel;
import java.util.*;

public interface ProjectService {

    String createProject(ProjectModel projectModel) throws Exception;

    String deleteProject(int projectid);

//    String deleteproject(String projectName);

    List<ProjectModel> getUserWorkspaces(int userId);
}
