package resume_managing.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import resume_managing.domain.Resume;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ResumeForm {

    private Long id;

    @NotBlank(message = "제목은 필수 항목입니다.")
    private String title;

    @NotBlank(message = "이름은 필수 항목입니다.")
    private String name;

    @NotBlank(message = "이메일은 필수 항목입니다.")
    @Email(message = "이메일 형식이 올바르지 않습니다.")
    private String email;

    @Valid
    private List<EducationForm> educations = new ArrayList<>();

    @Valid
    private List<CareerForm> careers = new ArrayList<>();

    public ResumeForm() {
    }

    // Entity -> DTO 변환 생성자
    public ResumeForm(Resume resume) {
        this.id = resume.getId();
        this.title = resume.getTitle();
        this.name = resume.getName();
        this.email = resume.getEmail();
        this.educations = resume.getEducations().stream()
                .map(EducationForm::new)
                .collect(Collectors.toList());
        this.careers = resume.getCareers().stream()
                .map(CareerForm::new)
                .collect(Collectors.toList());
    }

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<EducationForm> getEducations() { return educations; }
    public void setEducations(List<EducationForm> educations) { this.educations = educations; }
    public List<CareerForm> getCareers() { return careers; }
    public void setCareers(List<CareerForm> careers) { this.careers = careers; }

    // --- DTO to Entity 변환 메서드 ---
    public Resume toEntity() {
        Resume resume = new Resume(this.id, this.title, this.name, this.email);
        this.educations.stream()
                .map(EducationForm::toEntity)
                .forEach(resume::addEducation);
        this.careers.stream()
                .map(CareerForm::toEntity)
                .forEach(resume::addCareer);
        return resume;
    }
}
