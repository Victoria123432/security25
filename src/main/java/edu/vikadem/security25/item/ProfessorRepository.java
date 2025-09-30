package edu.vikadem.security25.item;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/*
@author admin
@security25
@class ProfessorRepository
@since 30.09.2025 - 23.25

*/
@Repository
public interface ProfessorRepository extends MongoRepository<Professor, String> {
}
