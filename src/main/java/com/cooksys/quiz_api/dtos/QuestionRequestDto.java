package com.cooksys.quiz_api.dtos;

import java.util.List;


public class QuestionRequestDto {
    private String text;
    private List<AnswerRequestDto> answers;
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public List<AnswerRequestDto> getAnswers() {
		return answers;
	}
	public void setAnswers(List<AnswerRequestDto> answers) {
		this.answers = answers;
	}
	public QuestionRequestDto(String text, List<AnswerRequestDto> answers) {
		super();
		this.text = text;
		this.answers = answers;
	}
    
    
}
