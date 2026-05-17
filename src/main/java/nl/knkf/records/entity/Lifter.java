package nl.knkf.records.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "lifters")
public class Lifter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String initial;

    @Column(nullable = false)
    private String surname;

    @Column
    private String country;

    public Lifter() {}

    public Lifter(String initial, String surname, String country) {
        this.initial = initial;
        this.surname = surname;
        this.country = country;
    }

    public Long getId() { return id; }

    public String getInitial() { return initial; }
    public void setInitial(String initial) { this.initial = initial; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
