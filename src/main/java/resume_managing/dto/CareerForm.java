package resume_managing.dto;

import jakarta.validation.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import resume_managing.domain.Career;
import java.time.LocalDate;

public class CareerForm {

    private Long id;

    @NotBlank(message = "회사명은 필수 항목입니다.")
    private String companyName;

    @NotBlank(message = "직책은 필수 항목입니다.")
    private String position;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    private String description;

    public CareerForm() {
    }

    // Entity -> DTO 변환 생성자
    public CareerForm(Career career) {
        this.id = career.getId();
        this.companyName = career.getCompanyName();
        this.position = career.getPosition();
        this.startDate = career.getStartDate();
        this.endDate = career.getEndDate();
        this.description = career.getDescription();
    }

    public Career toEntity() {
        return new Career(this.companyName, this.position, this.startDate, this.endDate, this.description);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
