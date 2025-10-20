package com.cooksys.quiz_api.entities;

import java.sql.Timestamp;
import java.util.List;
import java.util.ArrayList;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.GenerationType;
import jakarta.persistence.CascadeType;

@Entity
public class Question {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String text;

  @CreationTimestamp
  private Timestamp created;

  private boolean deleted = false;

  @ManyToOne
  @JoinColumn(name = "quiz_id")
  private Quiz quiz;

  @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Answer> answers = new ArrayList<>();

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

  public boolean isDeleted() {
	return deleted;
  }

  public void setDeleted(boolean deleted) {
	this.deleted = deleted;
  }

  public Quiz getQuiz() {
	return quiz;
  }

  public void setQuiz(Quiz quiz) {
	this.quiz = quiz;
  }

  public List<Answer> getAnswers() {
	return answers;
  }

  public void setAnswers(List<Answer> answers) {
	this.answers = answers;
  }
  
	public Question() {
		
	}

  public Question(Long id, String text, Timestamp created, boolean deleted, Quiz quiz, List<Answer> answers) {
	super();
	this.id = id;
	this.text = text;
	this.created = created;
	this.deleted = deleted;
	this.quiz = quiz;
	this.answers = answers;
  }
}
