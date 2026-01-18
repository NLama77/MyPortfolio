package com.my.portfolio.service;

import com.my.portfolio.dao.ExperienceRepository;
import com.my.portfolio.entity.Experience;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExperienceServiceImpl implements ExperienceService{

    private ExperienceRepository theExperienceRepository;

    @Autowired
    public ExperienceServiceImpl(ExperienceRepository theExperienceRepository){
        this.theExperienceRepository = theExperienceRepository;
    }

    @Override
    public List<Experience> findAll() {

        return theExperienceRepository.findAll();
    }

    @Override
    public void deleteById(int id) {

        theExperienceRepository.deleteById(id);
    }

    @Override
    public void save(Experience theExperience) {

        theExperienceRepository.save(theExperience);
    }
}
