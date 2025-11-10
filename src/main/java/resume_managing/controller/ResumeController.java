package resume_managing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import resume_managing.dto.ResumeDto;
import resume_managing.service.ResumeService;

@Controller
public class ResumeController {

    private final ResumeService resumeService;

    @Autowired
    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @GetMapping("/resumes/new")
    public String resume() {
        return "resume-form";
    }

    @PostMapping("/resumes/new")
    public String createResume(ResumeDto resumeDto) {
        resumeService.save(resumeDto);
        return "redirect:/";
    }
}
