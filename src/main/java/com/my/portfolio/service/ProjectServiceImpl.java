package com.my.portfolio.service;

import com.my.portfolio.dao.ProjectRepository;
import com.my.portfolio.entity.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService{

    private ProjectRepository theProjectRepository;

    @Autowired
    public ProjectServiceImpl(ProjectRepository theProjectRepository){
        this.theProjectRepository = theProjectRepository;
    }

    @Override
    public List<Project> findAll() {

        return theProjectRepository.findAll();
    }

    @Override
    public void deleteById(int id) {

        theProjectRepository.deleteById(id);
    }

    @Override
    public void saveProject(Project theProject) {

        theProjectRepository.save(theProject);
    }
}
