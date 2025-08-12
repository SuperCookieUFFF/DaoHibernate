package netology.daohibernate.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@IdClass(PersonId.class)
public class Person {
    @Id
    private String name;
    @Id
    private String surname;
    @Id
    private Integer age;

    private String passportNumber;
    private String city;


}

