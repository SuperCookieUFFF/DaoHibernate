package netology.daohibernate.Entity;

import jakarta.persistence.Id;

import java.io.Serializable;
import java.util.Objects;

public class PersonId implements Serializable {
    @Id
    private Long id;
    @Id
    private String passportNumber;

    public PersonId() {}

    public PersonId(Long id, String passportNumber) {
        this.id = id;
        this.passportNumber = passportNumber;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonId)) return false;
        PersonId that = (PersonId) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(passportNumber, that.passportNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, passportNumber);
    }
}
