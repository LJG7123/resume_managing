package resume_managing.dto;

import resume_managing.domain.Education;
import java.time.LocalDate;

public class EducationDto {
    private String schoolName;
    private String major;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;

    // --- Getters and Setters ---
    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public Education toEntity() {
        return new Education(schoolName, major, status, startDate, endDate);
    }
}
