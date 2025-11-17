package resume_managing.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import resume_managing.domain.Resume;
import resume_managing.dto.CareerForm;
import resume_managing.dto.EducationForm;
import resume_managing.dto.ResumeForm;
import resume_managing.repository.ResumeRepository;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;

    @Autowired
    public ResumeService(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    @Transactional
    public Long save(ResumeForm resumeForm) {
        Resume resume = resumeForm.toEntity();
        Resume savedResume = resumeRepository.save(resume);
        return savedResume.getId();
    }

    @Transactional
    public void update(Long id, ResumeForm resumeForm) {
        Resume resume = resumeRepository.findById(id).orElseThrow(IllegalArgumentException::new);
        resume.updateInfo(resumeForm.getTitle(), resumeForm.getName(), resumeForm.getEmail());
        resume.updateEducations(resumeForm.getEducations().stream().map(EducationForm::toEntity).toList());
        resume.updateCareers(resumeForm.getCareers().stream().map(CareerForm::toEntity).toList());
    }

    @Transactional
    public void delete(Long id) {
        resumeRepository.deleteById(id);
    }

    public List<Resume> findAllResumes() {
        return resumeRepository.findAll();
    }

    public Optional<Resume> findById(Long id) {
        return resumeRepository.findById(id);
    }
}
