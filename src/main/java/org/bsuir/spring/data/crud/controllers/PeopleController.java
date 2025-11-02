package org.bsuir.spring.data.crud.controllers;

import jakarta.validation.Valid;
import org.bsuir.spring.data.crud.model.Person;
import org.bsuir.spring.data.crud.repository.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.bsuir.spring.data.crud.dao.PeopleDAO;

@Controller
@RequestMapping("/people")
public class PeopleController {

    private final PeopleRepository peopleRepository;
    private final PeopleDAO peopleDAO;

    @Autowired
    public PeopleController(PeopleRepository peopleRepository, PeopleDAO peopleDAO) {
        this.peopleRepository = peopleRepository;
        this.peopleDAO = peopleDAO;
    }


    @GetMapping()
    public String index(Model model){
        List<Person> people = peopleDAO.getAll();
        model.addAttribute("people", people);
        return "people/index";
    }

    @GetMapping("/new")
    public String newPerson(@ModelAttribute("person") Person person){
        return "people/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("person") @Valid Person person, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            return "people/new";

        System.out.println("successfully saved");
        peopleRepository.save(person);
        return "redirect:/people";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model){
        Person person = peopleRepository.get(id);
        model.addAttribute("person", person);
        return "people/show";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") int id, Model model){
        Person person = peopleRepository.get(id);
        model.addAttribute("person", person);
        return "people/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("person") @Valid Person person, BindingResult bindingResult, @PathVariable("id")int id){
        if(bindingResult.hasErrors())
            return "people/edit";

        System.out.println("Successfully updated");
        peopleRepository.update(person, id);
        return "redirect:/people";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id){
        System.out.println("Successfully deleted");
        peopleRepository.delete(id);
        return "redirect:/people";
    }
}
