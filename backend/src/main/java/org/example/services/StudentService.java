package org.example.services;

import org.example.entities.Student;
import org.example.repositories.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService
{
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;

    public void addStudent(Student student)
    {
        log.info("L'étudiant {} à été été ajouté avec succès !", student.getName());
        studentRepository.save(student);
    }

    public boolean deleteStudent(Long id)
    {
        Optional<Student> result = studentRepository.findById(id);

        if (result.isEmpty())
        {
            log.warn("L'étudiant d'id : '{}' n'à pas été trouvé", id);
            return false;
        }
        else
        {
            studentRepository.deleteById(id);
            log.info("L'étudiant d'id : '{}' à été supprimé avec succès !", id);
            return true;
        }
    }

    public List<Student> listAll()
    {
        return studentRepository.findAll();
    }
}
