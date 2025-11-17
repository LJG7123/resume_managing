package resume_managing.dto;

import jakarta.validation.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import resume_managing.domain.Education;
import java.time.LocalDate;

public class EducationForm {

    private Long id;

    @NotBlank(message = "학교명은 필수 항목입니다.")
    private String schoolName;

    @NotBlank(message = "전공은 필수 항목입니다.")
    private String major;

    @NotBlank(message = "상태는 필수 항목입니다.")
    private String status;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public EducationForm() {
    }

    // Entity -> DTO 변환 생성자
    public EducationForm(Education education) {
        this.id = education.getId();
        this.schoolName = education.getSchoolName();
        this.major = education.getMajor();
        this.status = education.getStatus();
        this.startDate = education.getStartDate();
        this.endDate = education.getEndDate();
    }

    public Education toEntity() {
        return new Education(this.schoolName, this.major, this.status, this.startDate, this.endDate);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}
