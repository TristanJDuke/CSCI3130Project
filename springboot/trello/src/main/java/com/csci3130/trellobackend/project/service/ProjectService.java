package com.csci3130.trellobackend.project.service;

import com.csci3130.trellobackend.project.model.ProjectModel;

public interface ProjectService {

    String createProject(ProjectModel projectModel) throws Exception;

    String deleteProject(Long projectID);
}
