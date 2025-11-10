package resume_managing.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import resume_managing.domain.Resume;
import resume_managing.dto.CareerDto;
import resume_managing.dto.EducationDto;
import resume_managing.dto.ResumeDto;
import resume_managing.repository.ResumeRepository;

@ExtendWith(MockitoExtension.class)
public class ResumeServiceTest {

    @Mock
    private ResumeRepository resumeRepository;

    @InjectMocks
    private ResumeService resumeService;

    @Test
    public void testSaveResume() {
        ResumeDto resumeDto = createTestResumeDto();
        Resume resume = new Resume("test", "test", "test@email.com");
        given(resumeRepository.save(any(Resume.class))).willReturn(createMockResume(resume, 1L));
        given(resumeRepository.findById(1L)).willReturn(java.util.Optional.of(resume));

        Long id = resumeService.save(resumeDto);
        assertThat(id).isEqualTo(1L);
        assertThat(resumeService.findById(id)).isPresent();
        assertThat(resumeService.findById(id).get().getName()).isEqualTo("test");
    }

    private ResumeDto createTestResumeDto() {
        ResumeDto dto = new ResumeDto();
        dto.setName("test");
        dto.setEmail("test@email.com");

        EducationDto educationDto = new EducationDto();
        educationDto.setSchoolName("test school");
        educationDto.setMajor("test major");
        educationDto.setStatus("graduated");
        educationDto.setStartDate(LocalDate.of(2017, 3, 1));
        educationDto.setEndDate(LocalDate.of(2023, 2, 17));
        dto.setEducations(List.of(educationDto));

        CareerDto careerDto = new CareerDto();
        careerDto.setCompanyName("test company");
        careerDto.setPosition("test position");
        careerDto.setStartDate(LocalDate.now());
        careerDto.setEndDate(LocalDate.now());
        careerDto.setDescription("test description");
        dto.setCareers(List.of(careerDto));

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
