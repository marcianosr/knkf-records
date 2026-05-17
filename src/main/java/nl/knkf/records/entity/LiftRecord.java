package nl.knkf.records.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import nl.knkf.records.entity.enums.AgeCategory;
import nl.knkf.records.entity.enums.Gender;
import nl.knkf.records.entity.enums.LiftType;

@Entity
@Table(name = "lift_records")
public class LiftRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LiftType liftType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AgeCategory ageCategory;

    @Column(nullable = false)
    private String weightClass;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal weightLifted;

    @Column
    private LocalDate competitionDate;

    @Column
    private String location;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lifter_id", nullable = false)
    private Lifter lifter;

    public LiftRecord() {}

    public Long getId() { return id; }

    public LiftType getLiftType() { return liftType; }
    public void setLiftType(LiftType liftType) { this.liftType = liftType; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public AgeCategory getAgeCategory() { return ageCategory; }
    public void setAgeCategory(AgeCategory ageCategory) { this.ageCategory = ageCategory; }

    public String getWeightClass() { return weightClass; }
    public void setWeightClass(String weightClass) { this.weightClass = weightClass; }

    public BigDecimal getWeightLifted() { return weightLifted; }
    public void setWeightLifted(BigDecimal weightLifted) { this.weightLifted = weightLifted; }

    public LocalDate getCompetitionDate() { return competitionDate; }
    public void setCompetitionDate(LocalDate competitionDate) { this.competitionDate = competitionDate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Lifter getLifter() { return lifter; }
    public void setLifter(Lifter lifter) { this.lifter = lifter; }
}
