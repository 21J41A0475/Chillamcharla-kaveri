package modal;

import jakarta.persistence.*;
import jakarta.persistence.Table;

import java.time.LocalDate;
@Entity
@Table(name = "employee")
public class Employee {
    @Id
    private int id;
    @Column(name = "firstName")
    private String firstName;
    @Column(name ="lastName")
    private String lastName;
    @Column(nullable = false)
    private double salary;
    private LocalDate dob;
    private String gender;
    @Column(length = 200)
    private String email;
    private String city;

    public Employee() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Employee( String firstName, String lastName, double salary, LocalDate dob, String gender, String email, String city) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.dob = dob;
        this.gender = gender;
        this.email = email;
        this.city = city;
    }

}
