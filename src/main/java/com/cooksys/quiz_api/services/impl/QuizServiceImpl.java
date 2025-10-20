package com.cooksys.quiz_api.services.impl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cooksys.quiz_api.dtos.AnswerRequestDto;
import com.cooksys.quiz_api.dtos.QuestionRequestDto;
import com.cooksys.quiz_api.dtos.QuestionResponseDto;
import com.cooksys.quiz_api.dtos.QuizRequestDto;
import com.cooksys.quiz_api.dtos.QuizResponseDto;
import com.cooksys.quiz_api.entities.Answer;
import com.cooksys.quiz_api.entities.Question;
import com.cooksys.quiz_api.entities.Quiz;
import com.cooksys.quiz_api.mappers.AnswerMapper;
import com.cooksys.quiz_api.mappers.QuestionMapper;
import com.cooksys.quiz_api.mappers.QuizMapper;
import com.cooksys.quiz_api.repositories.AnswerRepository;
import com.cooksys.quiz_api.repositories.QuestionRepository;
import com.cooksys.quiz_api.repositories.QuizRepository;
import com.cooksys.quiz_api.services.QuizService;

@Service
public class QuizServiceImpl implements QuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final QuizMapper quizMapper;
    private final QuestionMapper questionMapper;
    private final Random random = new Random();

    public QuizServiceImpl(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            AnswerRepository answerRepository,
            QuizMapper quizMapper,
            QuestionMapper questionMapper
    ) {
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
        this.quizMapper = quizMapper;
        this.questionMapper = questionMapper;
    }

    @Override
    public List<QuizResponseDto> getAllQuizzes() {
        return quizMapper.entitiesToDtos(quizRepository.findAllByDeletedFalse());
    }

    @Override
    @Transactional
    public QuizResponseDto createQuiz(QuizRequestDto quizRequest) {
        if (quizRequest == null || quizRequest.getName() == null || quizRequest.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Quiz name is required");
        }

        if (quizRepository.existsByNameAndDeletedFalse(quizRequest.getName())) {
            throw new IllegalArgumentException("A quiz with that name already exists");
        }

        Optional<Quiz> maybeDeleted = quizRepository.findByName(quizRequest.getName());
        Quiz quiz;

        if (maybeDeleted.isPresent() && maybeDeleted.get().isDeleted()) {
            quiz = maybeDeleted.get();
            quiz.setDeleted(false);
            quizRepository.save(quiz);
        } else {
            quiz = new Quiz();
            quiz.setName(quizRequest.getName());
            quiz = quizRepository.save(quiz);
        }

        if (quizRequest.getQuestions() != null) {
            for (QuestionRequestDto qr : quizRequest.getQuestions()) {
                Question question = new Question();
                question.setText(qr.getText());
                question.setQuiz(quiz);
                question = questionRepository.save(question);

                if (qr.getAnswers() != null) {
                    for (AnswerRequestDto ar : qr.getAnswers()) {
                        Answer answer = new Answer();
                        answer.setText(ar.getText());
                        answer.setCorrect(ar.isCorrect());
                        answer.setQuestion(question);
                        answerRepository.save(answer);
                    }
                }
            }
        }

        Quiz fresh = quizRepository.findById(quiz.getId()).orElse(quiz);
        return quizMapper.entityToDto(fresh);
    }

    @Override
    @Transactional
    public QuizResponseDto deleteQuiz(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name required");
        }

        Quiz quiz = quizRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found"));

        if (quiz.isDeleted()) {
            throw new IllegalArgumentException("Quiz already deleted");
        }

        QuizResponseDto beforeDelete = quizMapper.entityToDto(quiz);

        quiz.setDeleted(true);
        quizRepository.save(quiz);

        List<Question> questions = questionRepository.findAllByQuizAndDeletedFalse(quiz);
        for (Question q : questions) {
            q.setDeleted(true);
            questionRepository.save(q);
        }

        return beforeDelete;
    }

    @Override
    @Transactional
    public QuizResponseDto renameQuiz(String name, String newName) {
        if (name == null || newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Both names required");
        }

        Quiz quiz = quizRepository.findByNameAndDeletedFalse(name)
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found or deleted"));

        if (!name.equals(newName) && quizRepository.existsByNameAndDeletedFalse(newName)) {
            throw new IllegalArgumentException("New name already in use");
        }

        quiz.setName(newName);
        quiz = quizRepository.save(quiz);
        return quizMapper.entityToDto(quiz);
    }

    @Override
    public QuestionResponseDto getRandomQuestion(String name) {
        Quiz quiz = quizRepository.findByNameAndDeletedFalse(name)
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found or deleted"));

        List<Question> questions = questionRepository.findAllByQuizAndDeletedFalse(quiz);
        if (questions.isEmpty()) {
            throw new IllegalArgumentException("No available questions");
        }

        Question chosen = questions.get(random.nextInt(questions.size()));
        return questionMapper.entityToDto(chosen); 
    }


    @Override
    @Transactional
    public QuizResponseDto addQuestion(String name, QuestionRequestDto questionRequest) {
        Quiz quiz = quizRepository.findByNameAndDeletedFalse(name)
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found or deleted"));

        Question question = new Question();
        question.setText(questionRequest.getText());
        question.setQuiz(quiz);
        question = questionRepository.save(question);

        if (questionRequest.getAnswers() != null) {
            for (AnswerRequestDto ar : questionRequest.getAnswers()) {
                Answer a = new Answer();
                a.setText(ar.getText());
                a.setCorrect(ar.isCorrect());
                a.setQuestion(question);
                answerRepository.save(a);
            }
        }

        return quizMapper.entityToDto(quizRepository.findById(quiz.getId()).orElse(quiz));
    }

    @Override
    @Transactional
    public QuestionResponseDto deleteQuestion(String name, Long questionId) {
        quizRepository.findByNameAndDeletedFalse(name)
                .orElseThrow(() -> new IllegalArgumentException("Quiz not found or deleted"));

        Question question = questionRepository.findByIdAndQuiz_Name(questionId, name)
                .orElseThrow(() -> new IllegalArgumentException("Question not found in the quiz"));

        if (question.isDeleted()) {
            throw new IllegalArgumentException("Question already deleted");
        }

        question.setDeleted(true);
        questionRepository.save(question);

        return questionMapper.entityToDto(question);
    }
}
