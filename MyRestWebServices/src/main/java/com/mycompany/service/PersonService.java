package com.mycompany.service;

import com.mycompany.dto.PersonRequest;
import com.mycompany.dto.PersonResponse;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PersonService {

    private final Map<Long, PersonResponse> db = new HashMap<>();
    private long idCounter = 1;

    public PersonResponse createPerson(PersonRequest request) {
        PersonResponse person = new PersonResponse();
        person.setId(idCounter++);
        person.setName(request.getName());
        person.setAge(request.getAge());
        db.put(person.getId(), person);
        return person;
    }

    public PersonResponse getPerson(Long id) {
        return db.get(id);
    }

    public List<PersonResponse> getAllPersons() {
        return new ArrayList<>(db.values());
    }

    public PersonResponse updatePerson(Long id, PersonRequest request) {
        PersonResponse existing = db.get(id);
        if (existing != null) {
            existing.setName(request.getName());
            existing.setAge(request.getAge());
        }
        return existing;
    }

    public boolean deletePerson(Long id) {
        return db.remove(id) != null;
    }
}
