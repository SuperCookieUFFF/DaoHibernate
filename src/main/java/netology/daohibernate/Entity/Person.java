package netology.daohibernate.Entity;

import jakarta.persistence.*;

@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passportNumber;
    private String city;
    private String name;
    private String surname;
    @Column(columnDefinition = "integer default 0")
    private Integer age;

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPassportNumber() { return passportNumber; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}

