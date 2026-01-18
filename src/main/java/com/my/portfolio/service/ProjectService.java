package com.my.portfolio.service;

import com.my.portfolio.entity.Project;

import java.util.List;

public interface ProjectService {

    // finding all project
    List<Project> findAll();

    // delete project by id
    void deleteById(int id);

    // save project
    void saveProject(Project theProject);

}
