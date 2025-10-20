package com.cooksys.quiz_api.dtos;

import java.util.List;

public class QuizRequestDto {
    private String name;
    private List<QuestionRequestDto> questions;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<QuestionRequestDto> getQuestions() {
		return questions;
	}
	public void setQuestions(List<QuestionRequestDto> questions) {
		this.questions = questions;
	}
	public QuizRequestDto(String name, List<QuestionRequestDto> questions) {
		super();
		this.name = name;
		this.questions = questions;
	}
    
    
}
