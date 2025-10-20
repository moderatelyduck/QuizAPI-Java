package com.cooksys.quiz_api.dtos;


public class AnswerRequestDto {
    private String text;
    private boolean correct;
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public boolean isCorrect() {
		return correct;
	}
	public void setCorrect(boolean correct) {
		this.correct = correct;
	}
	public AnswerRequestDto(String text, boolean correct) {
		super();
		this.text = text;
		this.correct = correct;
	}
    
    
}
