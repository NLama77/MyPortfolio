package com.my.portfolio.controller;

import com.my.portfolio.entity.Experience;
import com.my.portfolio.entity.Message;
import com.my.portfolio.entity.Project;
import com.my.portfolio.entity.Skill;
import com.my.portfolio.service.ExperienceService;
import com.my.portfolio.service.MessageService;
import com.my.portfolio.service.ProjectService;
import com.my.portfolio.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Controller
public class PublicController {

    private SkillService theSkillService;
    private ProjectService theProjectService;
    private MessageService theMessageService;
    private ExperienceService theExperienceService;

    @Autowired
    public PublicController(SkillService theSkillService, ProjectService theProjectService,
                            MessageService theMessageService, ExperienceService theExperienceService){

        this.theSkillService = theSkillService;
        this.theProjectService = theProjectService;
        this.theMessageService = theMessageService;
        this.theExperienceService = theExperienceService;
    }

    // adding Request Mapping for homepage
    @GetMapping("/")
    public String showHomepage(Model theModel){

        List<Skill> theSkill = theSkillService.findAll();
        List<Project> theProject = theProjectService.findAll();
        List<Experience> thExperience = theExperienceService.findAll();

        theModel.addAttribute("contact", new Message());
        theModel.addAttribute("skills", theSkill);
        theModel.addAttribute("projects", theProject);
        theModel.addAttribute("experiences", thExperience);

        return "home";
    }

    @PostMapping("/contact")
    public String contact(@ModelAttribute("contact") Message theMessage){
        theMessageService.saveMessage(theMessage);

        return "redirect:/";
    }


}
