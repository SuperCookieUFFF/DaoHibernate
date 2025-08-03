package netology.daohibernate.controller;


import netology.daohibernate.Entity.Person;
import netology.daohibernate.repository.PersonRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/people")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // Добавить человека
    @PostMapping
    public Person addPerson(@RequestBody Person person) {
        return personRepository.save(person);
    }

    // Получить всех людей
    @GetMapping
    public List<Person> getAllPeople() {
        return personRepository.findAll();
    }

    // Получить людей из конкретного города
    @GetMapping("/city/{city}")
    public List<Person> getPeopleByCity(@PathVariable String city) {
        return personRepository.findByCityOfLivingIgnoreCase(city);
    }
}
