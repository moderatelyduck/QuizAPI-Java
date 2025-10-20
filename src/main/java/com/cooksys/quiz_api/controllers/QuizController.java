package com.cooksys.quiz_api.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cooksys.quiz_api.dtos.QuestionRequestDto;
import com.cooksys.quiz_api.dtos.QuestionResponseDto;
import com.cooksys.quiz_api.dtos.QuizRequestDto;
import com.cooksys.quiz_api.dtos.QuizResponseDto;
import com.cooksys.quiz_api.services.QuizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {

  private final QuizService quizService;

  public QuizController(QuizService quizService) {
    this.quizService = quizService;
  }

  @GetMapping
  public List<QuizResponseDto> getAllQuizzes() {
    return quizService.getAllQuizzes();
  }

  @PostMapping
  public ResponseEntity<?> createQuiz(@RequestBody QuizRequestDto quizRequest) {
    try {
      QuizResponseDto created = quizService.createQuiz(quizRequest);
      // return 201 Created
      return ResponseEntity.created(URI.create("/quiz/" + created.getName())).body(created);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }

  @DeleteMapping("/{name}")
  public ResponseEntity<?> deleteQuiz(@PathVariable String name) {
    try {
      QuizResponseDto before = quizService.deleteQuiz(name);
      return ResponseEntity.ok(before);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.status(404).body(e.getMessage());
    }
  }

  @PatchMapping("/{name}/rename/{newName}")
  public ResponseEntity<?> renameQuiz(@PathVariable String name, @PathVariable String newName) {
    try {
      QuizResponseDto updated = quizService.renameQuiz(name, newName);
      return ResponseEntity.ok(updated);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }

  @GetMapping("/{name}/random")
  public ResponseEntity<?> getRandomQuestion(@PathVariable String name) {
    try {
      QuestionResponseDto q = quizService.getRandomQuestion(name);
      return ResponseEntity.ok(q);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.status(404).body(e.getMessage());
    }
  }

  @PatchMapping("/{name}/add")
  public ResponseEntity<?> addQuestion(@PathVariable String name, @RequestBody QuestionRequestDto questionRequest) {
    try {
      QuizResponseDto updated = quizService.addQuestion(name, questionRequest);
      return ResponseEntity.ok(updated);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.status(404).body(e.getMessage());
    }
  }

  @DeleteMapping("/{name}/delete/{questionId}")
  public ResponseEntity<?> deleteQuestion(@PathVariable String name, @PathVariable Long questionId) {
    try {
      QuestionResponseDto deleted = quizService.deleteQuestion(name, questionId);
      return ResponseEntity.ok(deleted);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.status(404).body(e.getMessage());
    }
  }

  public QuizService getQuizService() {
    return quizService;
  }

}
