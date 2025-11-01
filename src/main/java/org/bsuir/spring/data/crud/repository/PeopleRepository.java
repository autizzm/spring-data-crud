package org.bsuir.spring.data.crud.repository;

import org.bsuir.spring.data.crud.model.Person;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PeopleRepository {
    private List<Person> people = List.of(new Person(0, "test-1", 11, "email"),
            new Person(1, "test-2", 11, "email"));

    public void  save(Person person){

    }

    public List<Person> getAll(){
        return people;
    }

    public Person get(int id){
        return people.stream().filter(p -> p.getId() == id).toList().get(0);
    }


}
