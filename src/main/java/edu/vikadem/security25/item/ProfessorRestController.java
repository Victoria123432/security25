package edu.vikadem.security25.item;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
@author admin
@security25
@class ProfessorRestController
@since 30.09.2025 - 23.29

*/
@RestController
@RequestMapping("/api/v1/items")
@AllArgsConstructor
public class ProfessorRestController {
    private final ProfessorService service;

    @GetMapping
    public List<Professor> getProfessors() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Professor getOneProfessor(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public Professor deleteProfessor(@PathVariable String id) {
        service.deleteById(id);
        return null;
    }

    @PostMapping
    public Professor createProfessor(@RequestBody Professor professor) {
        return service.create(professor);
    }

    @PutMapping
    public Professor updateProfessor(@RequestBody Professor professor) {
        return service.update(professor);
    }

    @GetMapping("/hello/user")
    public String helloUser() {
        return "Hello User!";
    }

    @GetMapping("/hello/admin")
    public String helloAdmin() {
        return "Hello Admin!";
    }

    @GetMapping("/hello/unknown")
    public String helloUnknown() {
        return "Hello Unknown!";
    }
}
