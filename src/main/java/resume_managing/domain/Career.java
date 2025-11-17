package resume_managing.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Career {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "career_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id")
    private Resume resume;

    @Column(nullable = false)
    private String companyName;

    private String position;

    private LocalDate startDate;

    private LocalDate endDate;

    @Lob
    private String description;

    protected Career() {
        // JPA를 위한 기본 생성자
    }

    public Career(String companyName, String position, LocalDate startDate, LocalDate endDate, String description) {
        this.companyName = companyName;
        this.position = position;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
    }

    // --- Getter ---
    public Long getId() {
        return id;
    }

    public Resume getResume() {
        return resume;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getPosition() {
        return position;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getDescription() {
        return description;
    }

    // --- Setter (연관관계 설정용) ---
    void setResume(Resume resume) {
        this.resume = resume;
    }

    public void update(Career career) {
        System.out.println(career.startDate);
        this.companyName = career.companyName;
        this.position = career.position;
        this.startDate = career.startDate;
        this.endDate = career.endDate;
        this.description = career.description;
    }
}
