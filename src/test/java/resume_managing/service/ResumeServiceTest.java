package resume_managing.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import resume_managing.domain.Resume;
import resume_managing.dto.CareerForm;
import resume_managing.dto.EducationForm;
import resume_managing.dto.ResumeForm;
import resume_managing.repository.ResumeRepository;

@ExtendWith(MockitoExtension.class)
public class ResumeServiceTest {

    @Mock
    private ResumeRepository resumeRepository;

    @InjectMocks
    private ResumeService resumeService;

    @Test
    public void testSaveResume() {
        ResumeForm resumeForm = createTestResumeDto();
        Resume resume = resumeForm.toEntity();
        Resume savedResume = createMockResume(resume, 1L);

        given(resumeRepository.save(any(Resume.class))).willReturn(savedResume);

        Long id = resumeService.save(resumeForm);

        assertThat(id).isEqualTo(1L);
        verify(resumeRepository).save(any(Resume.class));
    }

    @Test
    public void testUpdateResume() {
        Long id = 1L;
        Resume resume = new Resume(null, "title", "test", "test");
        createMockResume(resume, id);

        ResumeForm updatedDto = createUpdatedResumeDto();

        given(resumeRepository.findById(id)).willReturn(Optional.of(resume));

        resumeService.update(id, updatedDto);

        assertThat(resume.getTitle()).isEqualTo("updated");
        verify(resumeRepository).findById(id);
    }

    private ResumeForm createTestResumeDto() {
        ResumeForm dto = new ResumeForm();
        dto.setTitle("test");
        dto.setName("test");
        dto.setEmail("test@email.com");

        EducationForm educationForm = new EducationForm();
        educationForm.setSchoolName("test school");
        educationForm.setMajor("test major");
        educationForm.setStatus("graduated");
        educationForm.setStartDate(LocalDate.of(2017, 3, 1));
        educationForm.setEndDate(LocalDate.of(2023, 2, 17));
        dto.setEducations(List.of(educationForm));

        CareerForm careerForm = new CareerForm();
        careerForm.setCompanyName("test company");
        careerForm.setPosition("test position");
        careerForm.setStartDate(LocalDate.now());
        careerForm.setEndDate(LocalDate.now());
        careerForm.setDescription("test description");
        dto.setCareers(List.of(careerForm));

        return dto;
    }

    private ResumeForm createUpdatedResumeDto() {
        ResumeForm dto = new ResumeForm();
        dto.setTitle("updated");
        dto.setName("test");
        dto.setEmail("test@email.com");

        EducationForm educationForm = new EducationForm();
        educationForm.setSchoolName("test school");
        educationForm.setMajor("test major");
        educationForm.setStatus("graduated");
        educationForm.setStartDate(LocalDate.of(2017, 3, 1));
        educationForm.setEndDate(LocalDate.of(2023, 2, 17));
        dto.setEducations(List.of(educationForm));

        CareerForm careerForm = new CareerForm();
        careerForm.setCompanyName("test company");
        careerForm.setPosition("test position");
        careerForm.setStartDate(LocalDate.now());
        careerForm.setEndDate(LocalDate.now());
        careerForm.setDescription("test description");
        dto.setCareers(List.of(careerForm));

        return dto;
    }

    private Resume createMockResume(Resume resume, Long id) {
        try {
            java.lang.reflect.Field idField = Resume.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(resume, id);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return resume;
    }
}
