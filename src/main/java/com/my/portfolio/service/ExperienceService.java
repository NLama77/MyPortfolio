package com.my.portfolio.service;

import com.my.portfolio.entity.Experience;

import java.util.List;


public interface ExperienceService {

    List<Experience> findAll();
    void deleteById(int id);
    void save(Experience theExperience);
}
