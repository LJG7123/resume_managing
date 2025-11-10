package resume_managing.dto;

import resume_managing.domain.Resume;

import java.util.ArrayList;
import java.util.List;

public class ResumeDto {
    private String title;
    private String name;
    private String email;
    private List<EducationDto> educations = new ArrayList<>();
    private List<CareerDto> careers = new ArrayList<>();

    // --- Getters and Setters ---
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<EducationDto> getEducations() {
        return educations;
    }

    public void setEducations(List<EducationDto> educations) {
        this.educations = educations;
    }

    public List<CareerDto> getCareers() {
        return careers;
    }

    public void setCareers(List<CareerDto> careers) {
        this.careers = careers;
    }

    // --- DTO to Entity 변환 메서드 ---
    public Resume toEntity() {
        Resume resume = new Resume(this.title, this.name, this.email);

        this.educations.stream()
                .map(EducationDto::toEntity)
                .forEach(resume::addEducation);

        this.careers.stream()
                .map(CareerDto::toEntity)
                .forEach(resume::addCareer);

        return resume;
    }
}
