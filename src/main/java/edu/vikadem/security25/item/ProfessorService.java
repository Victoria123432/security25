package edu.vikadem.security25.item;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/*
@author admin
@security25
@class ProfessorService
@since 30.09.2025 - 23.27

*/
@Service
@AllArgsConstructor
public class ProfessorService {
    private final ProfessorRepository repository;

    private List<Professor> professors;

    @PostConstruct
    void init() {
        professors.add(new Professor("1","Dana","professor1"));
        professors.add(new Professor("2","Sana","professor2"));
        professors.add(new Professor("3","Lana","professor3"));
        repository.saveAll(professors);
    }


    public List<Professor> getAll() {
        return repository.findAll();
    }

    public Professor getById(String id) {
        return repository.findById(id).get();
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Professor create(Professor professor) {
        return repository.save(professor);
    }

    public Professor update(Professor professor) {
        return repository.save(professor);
    }
}
