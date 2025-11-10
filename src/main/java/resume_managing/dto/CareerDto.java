package resume_managing.dto;

import resume_managing.domain.Career;
import java.time.LocalDate;

public class CareerDto {
    private String companyName;
    private String position;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;

    // --- Getters and Setters ---
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Career toEntity() {
        return new Career(companyName, position, startDate, endDate, description);
    }
}
