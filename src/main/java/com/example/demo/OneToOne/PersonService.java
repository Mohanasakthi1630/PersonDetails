package com.example.demo.OneToOne;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public String save(Person person){
        personRepository.save(person);
        return "Successfully Saved...";
    }

    public List<Person> getAll(){

        return personRepository.findAll();
    }

    public Person getById(Integer id) {
        return personRepository.findById(id).orElse(null);
    }

    public String update(Integer id, Person person) {

        Person existing = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found"));
        existing.setName(person.getName());

        if (person.getPersonDetails() != null) {
            if (existing.getPersonDetails() == null) {
                existing.setPersonDetails(person.getPersonDetails());
            } else {
                existing.getPersonDetails().setAadhar(person.getPersonDetails().getAadhar());
                existing.getPersonDetails().setMob(person.getPersonDetails().getMob());
                existing.getPersonDetails().setPan(person.getPersonDetails().getPan());
            }
        }
         personRepository.save(existing);
        return "Successfully Updated";
    }

    public String delete(Integer id){
        personRepository.deleteById(id);
        return "Successfully Deleted..";
    }


}