package com.example.bookmanagement.controller;

import com.example.bookmanagement.service.BookNotFoundException;
import graphql.GraphqlErrorBuilder;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.execution.ErrorType;

import org.springframework.web.bind.annotation.ControllerAdvice;

import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;

@ControllerAdvice
public class GlobalGraphQLExceptionHandler {

    @GraphQlExceptionHandler
    public GraphQLError handleBookNotFound(
            BookNotFoundException exception,
            DataFetchingEnvironment environment) {

        return GraphqlErrorBuilder.newError(environment)
                .errorType(ErrorType.NOT_FOUND)
                .message(exception.getMessage())
                .build();
    }
}