package resume_managing.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "education_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id")
    private Resume resume;

    @Column(nullable = false)
    private String schoolName;

    private String major;

    private String status;

    private LocalDate startDate;

    private LocalDate endDate;

    protected Education() {
        // JPA를 위한 기본 생성자
    }

    public Education(String schoolName, String major, String status, LocalDate startDate, LocalDate endDate) {
        this.schoolName = schoolName;
        this.major = major;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // --- Getter ---
    public Long getId() {
        return id;
    }

    public Resume getResume() {
        return resume;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public String getMajor() {
        return major;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    // --- Setter (연관관계 설정용) ---
    void setResume(Resume resume) {
        this.resume = resume;
    }

    public void update(Education education) {
        this.schoolName = education.schoolName;
        this.major = education.major;
        this.status = education.status;
        this.startDate = education.startDate;
        this.endDate = education.endDate;
    }
}
