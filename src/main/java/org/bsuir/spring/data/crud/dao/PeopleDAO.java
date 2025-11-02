package org.bsuir.spring.data.crud.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.bsuir.spring.data.crud.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PeopleDAO {
    private final EntityManagerFactory emf;

    @Autowired
    public PeopleDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public List<Person> getAll(){
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        List<Person> people = em.createQuery("FROM Person").getResultList();
        em.getTransaction().commit();
        return people;
    }
}
