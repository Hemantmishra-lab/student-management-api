package org.hemantmishra.jpacrudproject.service;

import org.hemantmishra.jpacrudproject.model.Student;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class  StudentService {

    // This map acts as your fake, in-memory database table
    private final Map<Long, Student> mockDatabase = new HashMap<>();
    private long idCounter = 1; // Automatically assigns IDs during Postman testing

    public Student createStudent(Student student) {
        // Automatically generate an ID if one isn't provided in Postman
        if (student.getId() == null) {
            student.setId(idCounter++);
        }

        // Save to our fake database map
        mockDatabase.put(student.getId(), student);
        return student;
    }

    public Student getStudent(Long id){
        return mockDatabase.get(id);
    }

    public Student updateStudent(Long id,Student updatedData){
        if(!mockDatabase.containsKey(id)) {
            return null;
        }
        updatedData.setId(id);
        mockDatabase.put(id,updatedData);
        return updatedData;
    }

    public boolean deleteStudent(Long id){
        if(!mockDatabase.containsKey(id)){
            return false;
        }
        mockDatabase.remove(id);
        return true;
    }
}
