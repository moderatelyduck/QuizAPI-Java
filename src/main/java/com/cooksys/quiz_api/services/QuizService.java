package com.cooksys.quiz_api.services;

import java.util.List;

import com.cooksys.quiz_api.dtos.QuizResponseDto;
import com.cooksys.quiz_api.dtos.AnswerRequestDto;
import com.cooksys.quiz_api.dtos.QuestionRequestDto;
import com.cooksys.quiz_api.dtos.QuestionResponseDto;
import com.cooksys.quiz_api.dtos.QuizRequestDto;

public interface QuizService {

  List<QuizResponseDto> getAllQuizzes();
  
  QuizResponseDto createQuiz(QuizRequestDto quizRequest);

  QuizResponseDto deleteQuiz(String name) throws IllegalArgumentException;

  QuizResponseDto renameQuiz(String name, String newName) throws IllegalArgumentException;

  QuestionResponseDto getRandomQuestion(String name) throws IllegalArgumentException;

  QuizResponseDto addQuestion(String name, QuestionRequestDto questionRequest) throws IllegalArgumentException;

  QuestionResponseDto deleteQuestion(String name, Long questionId) throws IllegalArgumentException;

}
