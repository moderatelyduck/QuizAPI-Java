package com.cooksys.quiz_api.dtos;

import java.sql.Timestamp;
import java.util.List;

public class QuestionResponseDto {

  private Long id;

  private String text;

  private Timestamp created;

  private List<AnswerResponseDto> answers;
  
  public QuestionResponseDto() {
  }

  public Long getId() {
	return id;
  }

  public void setId(Long id) {
	this.id = id;
  }

  public String getText() {
	return text;
  }

  public void setText(String text) {
	this.text = text;
  }

  public Timestamp getCreated() {
	return created;
  }

  public void setCreated(Timestamp created) {
	this.created = created;
  }

  public List<AnswerResponseDto> getAnswers() {
	return answers;
  }

  public void setAnswers(List<AnswerResponseDto> answers) {
	this.answers = answers;
  }
  
  

}
