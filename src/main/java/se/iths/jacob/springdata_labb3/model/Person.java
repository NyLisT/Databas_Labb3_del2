package se.iths.jacob.springdata_labb3.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "person")
public class Person {

    //Gillar inte att dessa är röda men det funkar även fast de är det...
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "income")
    private Double income;

    @Column(name = "dob")
    private LocalDate dob;

    public Person() {
    }
    
    public Person(String firstName, String lastName, Double income, LocalDate dob) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.income = income;
        this.dob = dob;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getDob() {
        return dob;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", income=" + income +
                ", dob=" + dob +
                '}';
    }
}
