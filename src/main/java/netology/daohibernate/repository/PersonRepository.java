package netology.daohibernate.repository;

import netology.daohibernate.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByCityOfLivingIgnoreCase(String cityOfLiving);
}

