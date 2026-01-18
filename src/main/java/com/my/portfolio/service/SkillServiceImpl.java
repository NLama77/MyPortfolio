package com.my.portfolio.service;

import com.my.portfolio.dao.SkillRepository;
import com.my.portfolio.entity.Skill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillServiceImpl implements SkillService{

    private SkillRepository theSkillRepository;

    @Autowired
    SkillServiceImpl(SkillRepository theSkillRepository){
        this.theSkillRepository = theSkillRepository;
    }

    @Override
    public List<Skill> findAll() {

        return theSkillRepository.findAll();
    }

    @Override
    public void deleteById(int id) {

        theSkillRepository.deleteById(id);
    }

    @Override
    public void saveSkill(Skill theSkill) {

        theSkillRepository.save(theSkill);
    }
}
