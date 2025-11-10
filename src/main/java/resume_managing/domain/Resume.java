package resume_managing.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resume_id")
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "resume", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Education> educations = new ArrayList<>();

    @OneToMany(mappedBy = "resume", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Career> careers = new ArrayList<>();

    protected Resume() {
        // JPA를 위한 기본 생성자
    }

    public Resume(String title, String name, String email) {
        this.title = title;
        this.name = name;
        this.email = email;
    }

    public static Resume empty() {
        return new Resume("", "", "");
    }

    // --- Getter ---
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<Education> getEducations() {
        return educations;
    }

    public List<Career> getCareers() {
        return careers;
    }

    // --- 연관관계 편의 메서드 ---
    public void addEducation(Education education) {
        educations.add(education);
        education.setResume(this);
    }

    public void addCareer(Career career) {
        careers.add(career);
        career.setResume(this);
    }

    public void update(Resume resume) {
        title = resume.getTitle();
        name = resume.getName();
        email = resume.getEmail();

        educations.clear();
        resume.getEducations().forEach(this::addEducation);

        careers.clear();
        resume.getCareers().forEach(this::addCareer);
    }
}
