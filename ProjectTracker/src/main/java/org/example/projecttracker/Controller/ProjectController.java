package org.example.projecttracker.Controller;

import jakarta.validation.Valid;
import org.example.projecttracker.ApiResponse.ApiResponse;
import org.example.projecttracker.Model.Project;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    ArrayList<Project> projects=new ArrayList<>();

    @PostMapping("/add-project")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        for(Project p:projects){
            if(project.getId().equals(p.getId())){
                return ResponseEntity.status(400).body("Project already exists");
            }
        }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("Project added successfully"));
    }

    @GetMapping("/get-all-project")
    public ResponseEntity<?> getProjects() {
        return ResponseEntity.status(200).body(projects);
    }

    @PutMapping("/update-project/{id}")
    public ResponseEntity<?> updateProject(@PathVariable String id,@RequestBody @Valid Project project,Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        for (int i = 0; i < projects.size(); i++) {
            if(projects.get(i).getId().equals(id)) {
                projects.set(i, project);
                return ResponseEntity.status(200).body(new ApiResponse("project with id "+id+" updated successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project with id "+id+" not found"));
    }

    @DeleteMapping("/delete-project/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable String id) {
        for(Project project:projects) {
            if(project.getId().equals(id)) {
                projects.remove(project);
                return ResponseEntity.status(200).body(new ApiResponse("project with id "+id+" deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project not found"));
    }

    @PutMapping("/update-project-status/{id}")
    public ResponseEntity<?> projectStatus(@PathVariable String id) {

        for(Project project:projects) {
            if(project.getId().equals(id)) {
                if(project.getStatus().equalsIgnoreCase("Completed")) {
                    return ResponseEntity.status(400).body("Project status is completed can not be changed");
                }
                if(project.getStatus().equalsIgnoreCase("not started")) {
                    project.setStatus("in progress");
                    return ResponseEntity.status(200).body("Project status changed to in progress");
                }
                if(project.getStatus().equalsIgnoreCase("in Progress")) {
                    project.setStatus("Completed");
                    return ResponseEntity.status(200).body("Project status changed to Completed");
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project not found"));
    }

    @GetMapping("/get-project-by-title/{title}")
    public ResponseEntity<?> getProjectByTitle(@PathVariable String title) {

        for (Project project:projects) {
            if(project.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(project);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project not found"));
    }

    @GetMapping("/get-projects-by-company/{companyName}")
    public ResponseEntity<?> getProjectsByCompany(@PathVariable String companyName){
        ArrayList<Project> projectsByCompany=new ArrayList<>();
        for(Project project:projects) {
            if(project.getCompanyName().equalsIgnoreCase(companyName)) {
                projectsByCompany.add(project);
            }
        }
        if(projectsByCompany.size()==0) {
            return ResponseEntity.status(400).body(new ApiResponse("no projects belong to this company"));
        }
        return ResponseEntity.status(200).body(projectsByCompany);
    }

}
