package com.wipro.sunil.quizapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.sunil.quizapp.entities.QuestionWrapper;
import com.wipro.sunil.quizapp.entities.Quiz;
import com.wipro.sunil.quizapp.service.QuizService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/quiz")
public class QuizController {

	private final QuizService quizService;
	


    
    @PostMapping("/create")
    public Quiz createQuiz(
            @RequestParam String category,
            @RequestParam String level,               
            @RequestParam String title) {
        return quizService.createQuiz(category, level, title);
    }
    
    
    
    @GetMapping("/get/{id}")                  
    public List<QuestionWrapper> getQuizID(@PathVariable Integer id){
        return quizService.getQuizQuestions(id);
    }
    
    
    
    

    
}
