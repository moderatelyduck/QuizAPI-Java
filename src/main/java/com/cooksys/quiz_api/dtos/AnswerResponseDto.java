package com.cooksys.quiz_api.dtos;


public class AnswerResponseDto {

  private Long id;

  private String text;
  
  public AnswerResponseDto() {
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

  public AnswerResponseDto(Long id, String text) {
	super();
	this.id = id;
	this.text = text;
  }
  
  

}
