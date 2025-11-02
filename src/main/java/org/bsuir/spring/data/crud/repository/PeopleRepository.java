package org.bsuir.spring.data.crud.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.bsuir.spring.data.crud.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PeopleRepository {
    //TODO remove the list
    private List<Person> people = List.of(new Person(0, "test-1", 11, "email"),
            new Person(1, "test-2", 11, "email"));
    private EntityManagerFactory emf;

    @Autowired
    public PeopleRepository(EntityManagerFactory emf){
        this.emf = emf;
    }

    public void delete(int id){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Person person = em.find(Person.class, id);
        em.remove(person);
        em.getTransaction().commit();
    }

    public void update(Person person, int id){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Person personOriginal = em.find(Person.class, id);
        personOriginal.setAge(person.getAge());
        personOriginal.setName(person.getName());
        personOriginal.setEmail(person.getEmail());
        em.getTransaction().commit();
    }

    public void save(Person person){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(person);
        em.getTransaction().commit();
        em.close();
    }

    public Person get(int id){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Person person = em.find(Person.class, id);
        em.getTransaction().commit();
        em.close();
        return person;
        //return people.stream().filter(p -> p.getId() == id).toList().get(0);
    }


}
