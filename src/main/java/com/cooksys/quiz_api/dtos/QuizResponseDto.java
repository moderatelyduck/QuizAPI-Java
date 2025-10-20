package com.cooksys.quiz_api.dtos;

import java.sql.Timestamp;
import java.util.List;


public class QuizResponseDto {

  private Long id;

  private String name;

  private Timestamp created;

  public List<QuestionResponseDto> questions;
  
  public QuizResponseDto() {
  }

  public Long getId() {
	return id;
  }

  public void setId(Long id) {
	this.id = id;
  }

  public String getName() {
	return name;
  }

  public void setName(String name) {
	this.name = name;
  }

  public Timestamp getCreated() {
	return created;
  }

  public void setCreated(Timestamp created) {
	this.created = created;
  }

  public List<QuestionResponseDto> getQuestions() {
	return questions;
  }

  public void setQuestions(List<QuestionResponseDto> questions) {
	this.questions = questions;
  }

  public QuizResponseDto(Long id, String name, Timestamp created, List<QuestionResponseDto> questions) {
	super();
	this.id = id;
	this.name = name;
	this.created = created;
	this.questions = questions;
  }
  
  

}
