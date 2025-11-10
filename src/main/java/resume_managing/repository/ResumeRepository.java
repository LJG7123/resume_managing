package resume_managing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import resume_managing.domain.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
}
