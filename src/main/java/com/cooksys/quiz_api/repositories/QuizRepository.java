package com.cooksys.quiz_api.repositories;

import java.util.List;

import com.cooksys.quiz_api.entities.Quiz;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;



@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {

  List<Quiz> findAllByDeletedFalse();
  
  Optional<Quiz> findByName(String name);

  Optional<Quiz> findByNameAndDeletedFalse(String name);

  boolean existsByNameAndDeletedFalse(String name);

  // TODO: Do you need any derived queries? If so add them here.

}
