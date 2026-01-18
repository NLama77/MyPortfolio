package com.my.portfolio.service;


import com.my.portfolio.entity.Skill;

import java.util.List;

public interface SkillService {

    // finding all skills
    List<Skill> findAll();

    // delete skill by id
    void deleteById(int id);

    // save skills
    void saveSkill(Skill theSkill);
}
