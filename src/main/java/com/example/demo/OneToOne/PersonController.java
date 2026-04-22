package com.example.demo.OneToOne;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/as")
public class PersonController {
    @Autowired
    private PersonService personService;

    @PostMapping("/save")
    public String save(@RequestBody Person person){
        return personService.save(person);
    }

    @GetMapping("/getAll")
    public List<Person> getAll(){
        return personService.getAll();
    }

    @PostMapping("/get/{id}")
    public Person getByid(@PathVariable Integer id){
        return personService.getById(id);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable Integer id, @RequestBody Person person){
         return personService.update(id, person);

    }

    @DeleteMapping("/delete/{id}")
    public String deleteByid(@PathVariable Integer id){
        return personService.delete(id);
    }

}
