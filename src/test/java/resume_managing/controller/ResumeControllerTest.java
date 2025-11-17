package resume_managing.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import resume_managing.domain.Resume;
import resume_managing.dto.ResumeForm;
import resume_managing.repository.ResumeRepository;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class ResumeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ResumeRepository resumeRepository;

    @Test
    @DisplayName("유효한 데이터로 이력서 생성을 요청하면, DB에 저장되고 이력서 목록으로 리다이렉트된다.")
    void createResume_Success() throws Exception {
        String title = "test";
        String name = "test name";
        String email = "test@email.com";

        mockMvc.perform(post("/resumes/new")
                        .param("title", title)
                        .param("name", name)
                        .param("email", email)
                )
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/resumes"));

        List<Resume> resumes = resumeRepository.findAll();
        assertThat(resumes).hasSize(1);
        assertThat(resumes.getFirst().getTitle()).isEqualTo(title);
        assertThat(resumes.getFirst().getName()).isEqualTo(name);
        assertThat(resumes.getFirst().getEmail()).isEqualTo(email);
    }

    @Test
    @DisplayName("필수값이 누락된 채로 이력서 생성을 요청하면, DB에 저장되지 않고 다시 폼을 다시 보여준다.")
    void createResume_Fails() throws Exception {
        mockMvc.perform(post("/resumes/new")
                .param("title", "")
                .param("name", "test name")
                .param("email", "test@email.com")
        )
                .andExpect(status().isOk())
                .andExpect(view().name("resume-form"))
                .andExpect(model().hasErrors())
                .andExpect(model().attributeHasFieldErrors("resume", "title"));

        mockMvc.perform(post("/resumes/new")
                .param("title", "test")
                .param("name", "")
                .param("email", "test@email.com")
        )
                .andExpect(status().isOk())
                .andExpect(view().name("resume-form"))
                .andExpect(model().hasErrors())
                .andExpect(model().attributeHasFieldErrors("resume", "name"));

        mockMvc.perform(post("/resumes/new")
                .param("title", "test")
                .param("name", "test name")
                .param("email", "")
        )
                .andExpect(status().isOk())
                .andExpect(view().name("resume-form"))
                .andExpect(model().hasErrors())
                .andExpect(model().attributeHasFieldErrors("resume", "email"))
                .andExpect(model().attributeHasFieldErrorCode("resume", "email", "NotBlank"));

        mockMvc.perform(post("/resumes/new")
                .param("title", "test")
                .param("name", "test name")
                .param("email", "test")
        )
                .andExpect(status().isOk())
                .andExpect(view().name("resume-form"))
                .andExpect(model().hasErrors())
                .andExpect(model().attributeHasFieldErrors("resume", "email"))
                .andExpect(model().attributeHasFieldErrorCode("resume", "email", "Email"));
    }


    @Test
    @DisplayName("이력서 수정을 요청하면, DB에 이력서가 수정되고 이력서 목록으로 리다이렉트된다.")
    void updateResumeTest() throws Exception {
        ResumeForm createDto = createTestDto();
        Resume saved = resumeRepository.save(createDto.toEntity());
        Long id = saved.getId();
        String updatedTitle = "updated";

        mockMvc.perform(put("/resumes/" + id)
                        .param("title", updatedTitle)
                        .param("name", "test name")
                        .param("email", "test@email.com")
                )
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/resumes"));

        Resume updated = resumeRepository.findById(id).orElseThrow();
        assertThat(updated.getTitle()).isEqualTo(updatedTitle);
    }

    @Test
    @DisplayName("이력서 삭제를 요청하면, DB에서 이력서가 삭제된다.")
    void deleteResumeTest() throws Exception {
        ResumeForm createDto = createTestDto();
        Resume saved = resumeRepository.save(createDto.toEntity());
        Long id = saved.getId();
        assertThat(resumeRepository.findById(id)).isPresent();

        mockMvc.perform(delete("/resumes/" + id))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/resumes"));

        assertThat(resumeRepository.findById(id)).isNotPresent();
    }

    ResumeForm createTestDto() {
        ResumeForm dto = new ResumeForm();
        dto.setTitle("test");
        dto.setName("test name");
        dto.setEmail("test@email.com");

        return dto;
    }
}
