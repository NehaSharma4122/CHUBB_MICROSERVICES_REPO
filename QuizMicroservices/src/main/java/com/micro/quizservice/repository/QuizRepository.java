package com.micro.quizservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.micro.quizservice.entity.Quiz;

public interface QuizRepository extends MongoRepository<Quiz, String>{
	
}
