package resume_managing.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import resume_managing.domain.Resume;
import resume_managing.dto.CareerDto;
import resume_managing.dto.EducationDto;
import resume_managing.dto.ResumeDto;
import resume_managing.repository.ResumeRepository;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;

    @Autowired
    public ResumeService(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    @Transactional
    public Long save(ResumeDto resumeDto) {
        Resume resume = resumeDto.toEntity();
        Resume savedResume = resumeRepository.save(resume);
        return savedResume.getId();
    }

    @Transactional
    public void update(Long id, ResumeDto resumeDto) {
        Resume resume = resumeRepository.findById(id).orElseThrow(IllegalArgumentException::new);
        resume.updateInfo(resumeDto.getTitle(), resumeDto.getName(), resumeDto.getEmail());
        resume.updateEducations(resumeDto.getEducations().stream().map(EducationDto::toEntity).toList());
        resume.updateCareers(resumeDto.getCareers().stream().map(CareerDto::toEntity).toList());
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
