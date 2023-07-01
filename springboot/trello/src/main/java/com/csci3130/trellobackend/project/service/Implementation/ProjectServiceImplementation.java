package com.csci3130.trellobackend.project.service.Implementation;

import com.csci3130.trellobackend.project.model.ProjectModel;
import com.csci3130.trellobackend.project.repository.ProjectRepository;
import com.csci3130.trellobackend.project.service.ProjectService;
import com.csci3130.trellobackend.user.model.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.csci3130.trellobackend.board.model.BoardModel;
import com.csci3130.trellobackend.board.repository.BoardRepository;
import com.csci3130.trellobackend.user.repository.UserRepository;

import java.util.List;

@Service
public class ProjectServiceImplementation implements ProjectService {

    @Autowired
    ProjectRepository projectRepository;

    @Autowired UserRepository userRepository;

    @Autowired BoardRepository boardRepo;




    @Override
    public String createProject(ProjectModel projectModel){
        projectRepository.save(projectModel);
        return "Project data successfully created";
    }




    public String deleteProject(int projectID){
        projectRepository.deleteById(projectID);
        return "Project data successfully deleted";
    }
    @Override
    public List<ProjectModel> getUserWorkspaces(int userId) {
        UserModel user = userRepository.findById((long) userId).orElseThrow(() -> new IllegalArgumentException("User not found"));

        return user.getProjects();
    }


    public ProjectModel updateWorkspace(String name, String description, int ID) {

        ProjectModel workspace = projectRepository.getReferenceById(ID);
        workspace.setProjectDescription(description);
        workspace.setProjectName(name);
        return projectRepository.save(workspace);
    }

    public ProjectModel addUserToWorkspace(int id, String email) {
        ProjectModel workspace = projectRepository.getReferenceById(id);
        workspace.addMember(userRepository.findByEmail(email));
        return projectRepository.save(workspace);
    }

    public ProjectModel addBoardToWorkspace(int id, String title) {
        ProjectModel workspace = projectRepository.getReferenceById(id);
        BoardModel board = new BoardModel(title);
        board = boardRepo.saveAndFlush(board);
        workspace.addBoard(board);
        return projectRepository.saveAndFlush(workspace);
    }

    public ProjectModel deleteBoardInWorkspace(int workspaceID, int boardID) {
        ProjectModel workspace = projectRepository.getReferenceById(workspaceID);
        List<BoardModel> boards = workspace.getBoards();
        boards.remove(boardRepo.getReferenceById(boardID));
        workspace.setBoards(boards);
        return projectRepository.save(workspace);
    }
}
