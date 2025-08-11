package netology.daohibernate.controller;

import netology.daohibernate.Entity.Person;
import netology.daohibernate.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/people")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    // Добавить человека
    @PostMapping
    public Person addPerson(@RequestBody Person person) {
        return personService.savePerson(person);
    }

    // Получить всех людей
    @GetMapping
    public List<Person> getAllPeople() {
        return personService.getAllPersons();
    }

    // Получить людей из конкретного города
    @GetMapping("/city/{city}")
    public List<Person> getPeopleByCity(@PathVariable String city) {
        return personService.getPersonsByCity(city);
    }
}

