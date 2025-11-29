package com.micro.quizservice.entity;

import lombok.Data;

@Data
public class QuizDTO {
	String categoryName;
	Integer numQuestions;
	String title;	
}