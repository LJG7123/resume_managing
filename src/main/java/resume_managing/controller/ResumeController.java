package resume_managing.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import resume_managing.domain.Resume;
import resume_managing.dto.ResumeDto;
import resume_managing.service.ResumeService;

@Controller
public class ResumeController {

    private final ResumeService resumeService;

    @Autowired
    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @GetMapping("/resumes")
    public String listAllResumes(Model model) {
        List<Resume> resumes = resumeService.findAllResumes();
        model.addAttribute("resumes", resumes);
        return "resume-list";
    }

    @GetMapping("/resumes/new")
    public String resume(Model model) {
        model.addAttribute("resume", Resume.empty());
        return "resume-form";
    }

    @GetMapping("/resumes/{id}")
    public String editResume(@PathVariable Long id, Model model) {
        Resume resume = resumeService.findById(id).orElseThrow(IllegalArgumentException::new);
        model.addAttribute("resume", resume);
        return "resume-form";
    }

    @PostMapping("/resumes/new")
    public String createResume(ResumeDto resumeDto) {
        resumeService.save(resumeDto);
        return "redirect:/resumes";
    }

    @PutMapping("/resumes/{id}")
    public String updateResume(@PathVariable Long id, ResumeDto resumeDto) {
        resumeService.update(id, resumeDto);
        return "redirect:/resumes";
    }

    @DeleteMapping("/resumes/{id}")
    public String deleteResume(@PathVariable Long id) {
        resumeService.delete(id);
        return "redirect:/resumes";
    }
}
