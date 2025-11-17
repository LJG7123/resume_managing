package resume_managing.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import resume_managing.domain.Resume;
import resume_managing.dto.ResumeForm;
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
        model.addAttribute("resume", new ResumeForm());
        return "resume-form";
    }

    @GetMapping("/resumes/{id}")
    public String editResume(@PathVariable Long id, Model model) {
        Resume resume = resumeService.findById(id).orElseThrow(IllegalArgumentException::new);
        model.addAttribute("resume", new ResumeForm(resume));
        return "resume-form";
    }

    @PostMapping("/resumes/new")
    public String createResume(@Valid @ModelAttribute("resume") ResumeForm resumeForm, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "resume-form";
        }
        resumeService.save(resumeForm);
        return "redirect:/resumes";
    }

    @PutMapping("/resumes/{id}")
    public String updateResume(@PathVariable Long id, @Valid @ModelAttribute("resume") ResumeForm resumeForm, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "resume-form";
        }
        resumeService.update(id, resumeForm);
        return "redirect:/resumes";
    }

    @DeleteMapping("/resumes/{id}")
    public String deleteResume(@PathVariable Long id) {
        resumeService.delete(id);
        return "redirect:/resumes";
    }
}
