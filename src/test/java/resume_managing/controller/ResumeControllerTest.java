package resume_managing.controller;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import resume_managing.domain.Resume;
import resume_managing.dto.ResumeDto;
import resume_managing.service.ResumeService;

@SpringBootTest
@Transactional
public class ResumeControllerTest {

    @Autowired
    private ResumeService resumeService;

    @Test
    @DisplayName("이력서 생성 메소드를 호출하면, DB에 이력서가 저장된다.")
    void createResumeTest() {
        ResumeDto resumeDto = createTestDto();

        resumeService.save(resumeDto);

        List<Resume> resumes = resumeService.findAllResumes();
        assertThat(resumes).hasSize(1);
        assertThat(resumes.getFirst().getTitle()).isEqualTo("test");
        assertThat(resumes.getFirst().getName()).isEqualTo("testname");
        assertThat(resumes.getFirst().getEmail()).isEqualTo("test@email.com");
    }

    @Test
    @DisplayName("이력서 수정 메소드를 호출하면, DB에 이력서가 수정된다.")
    void updateResumeTest() {
        ResumeDto createDto = createTestDto();
        resumeService.save(createDto);

        Long id = resumeService.findAllResumes().getFirst().getId();
        ResumeDto updateDto = createUpdateDto();
        resumeService.update(id, updateDto);

        Optional<Resume> updated = resumeService.findById(id);
        assertThat(updated).isPresent();
        assertThat(updated.get().getTitle()).isEqualTo("updated");
    }

    @Test
    @DisplayName("이력서 삭제 메소드를 호출하면, DB에서 이력서가 삭제된다.")
    void deleteResumeTest() {
        ResumeDto createDto = createTestDto();
        resumeService.save(createDto);

        Long id = resumeService.findAllResumes().getFirst().getId();
        resumeService.delete(id);

        List<Resume> resumes = resumeService.findAllResumes();
        assertThat(resumes).isEmpty();
    }

    ResumeDto createTestDto() {
        ResumeDto dto = new ResumeDto();
        dto.setTitle("test");
        dto.setName("testname");
        dto.setEmail("test@email.com");

        return dto;
    }

    ResumeDto createUpdateDto() {
        ResumeDto dto = createTestDto();
        dto.setTitle("updated");

        return dto;
    }
}
