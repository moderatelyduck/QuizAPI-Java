package com.cooksys.quiz_api.repositories;

import com.cooksys.quiz_api.entities.Question;
import com.cooksys.quiz_api.entities.Quiz;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;


// You may think you don't need this Repository, but remember each Repository interface
// only allows you to interact with the 1 table it maps to, so in order to save or retrieve
// questions directly you need to use this interface. You can still access Questions stored on a Quiz
// without using this interface.
@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

	// find a question by id only if it's not marked deleted
	  Optional<Question> findByIdAndDeletedFalse(Long id);

	  // find a question by id and quiz name (to ensure the question belongs to that quiz)
	  Optional<Question> findByIdAndQuiz_Name(Long id, String name);

	  // find all non-deleted questions for a quiz (by Quiz entity)
	  List<Question> findAllByQuizAndDeletedFalse(Quiz quiz);

	  // find all non-deleted questions for a quiz by quiz name
	  List<Question> findAllByQuiz_NameAndDeletedFalse(String name);
  // TODO: Do you need any derived queries? If so add them here.

}
