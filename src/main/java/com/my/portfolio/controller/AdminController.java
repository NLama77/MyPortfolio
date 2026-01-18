package com.my.portfolio.controller;


import com.my.portfolio.entity.Experience;
import com.my.portfolio.entity.Project;
import com.my.portfolio.entity.Skill;
import com.my.portfolio.service.ExperienceService;
import com.my.portfolio.service.ProjectService;
import com.my.portfolio.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
public class AdminController {

    private ProjectService theProjectService;
    private SkillService theSkillService;
    private ExperienceService theExperienceService;

    @Autowired
    public AdminController(ProjectService theProjectService, SkillService theSkillService,ExperienceService theExperienceService){
        this.theProjectService = theProjectService;
        this.theSkillService = theSkillService;
        this.theExperienceService = theExperienceService;
    }

    // adding endpoint for admin control
    // should be able to add new skills and projects
    @GetMapping("/admin")
    public String adminPanel(Model theModel){
        // Fetch current data to populate the "Delete" lists
        theModel.addAttribute("projects", theProjectService.findAll());
        theModel.addAttribute("skills", theSkillService.findAll());
        theModel.addAttribute("experiences", theExperienceService.findAll());

        // Provide empty objects for the "Add" forms
        theModel.addAttribute("skill", new Skill());
        theModel.addAttribute("project", new Project());
        theModel.addAttribute("experience", new Experience());

        return "admin";
    }

    @PostMapping("/saveProject")
    public String saveProject(@ModelAttribute("project") Project theProject,
                              @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        // 1. Check if a new file was actually uploaded
        if (imageFile != null && !imageFile.isEmpty()) {

            // 2. Define where to save the image in your project
            String uploadDir = "src/main/resources/static/images/";
            String fileName = imageFile.getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);

            // 3. Ensure the directory exists
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 4. Save the file to the file system
            try (InputStream inputStream = imageFile.getInputStream()) {
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            }

            // 5. Update the String path in your Project entity for the database
            theProject.setImageUrl("/images/" + fileName);
        }

        // 6. Save the entity (text and the new image path)
        theProjectService.saveProject(theProject);

        return "redirect:/admin";
    }
    @PostMapping("/saveSkill")
    public String saveSkill(@ModelAttribute("skill") Skill theSkill){

        theSkillService.saveSkill(theSkill);

        return "redirect:/admin";
    }

    @PostMapping("/saveExperience")
    public String saveExperience(@ModelAttribute("experience") Experience theExperience){

        theExperienceService.save(theExperience);

        return "redirect:/admin";
    }

    // Delete mapping
    @PostMapping("/deleteProject")
    public String deleteProject(@RequestParam("id") int Id){
        theProjectService.deleteById(Id);

        return "redirect:/admin";
    }

    @PostMapping("/deleteSkill")
    public String deleteSkill(@RequestParam("id") int Id){
        theSkillService.deleteById(Id);

        return "redirect:/admin";
    }

    @PostMapping("/deleteExperience")
    public String deleteExperience(@RequestParam("id") int Id){
        theExperienceService.deleteById(Id);

        return "redirect:/admin";
    }



}
