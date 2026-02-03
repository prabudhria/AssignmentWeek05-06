package com.ria.acmetesting.exceptionhandling;

import com.ria.acmetesting.dtos.ErrorResponse;
import com.ria.acmetesting.exceptionhandling.exceptions.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
@Slf4j
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    private ResponseEntity<Object> buildErrorResponse(Exception ex, String message, HttpStatus status, WebRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getDescription(false).replace("uri=", "")
        );
        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(value = {TestHasEndedException.class})
    public ResponseEntity<Object> examEndedExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "The test has ended, please select next subject or finish", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = RequiredStudentFieldNullException.class)
    public ResponseEntity<Object> studentNameOrAgeNullExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "The name, age or username cannot be null", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = StudentNotFoundException.class)
    public ResponseEntity<Object> studentNotFoundExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Student not found", HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(value = WrongOptionSelectedException.class)
    public ResponseEntity<Object> wrongOptionSelectedExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Wrong option selected, please select A, B, C or D", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = SubjectNotFoundException.class)
    public ResponseEntity<Object> subjectNotFoundExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Subject not found", HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(value = RequiredQuestionFieldNullException.class)
    public ResponseEntity<Object> requiredQuestionFieldNullExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Question statement, subject, options and answer cannot be null", HttpStatus.NOT_ACCEPTABLE, request);
    }

    @ExceptionHandler(value = LevelDoesNotExistException.class)
    public ResponseEntity<Object> levelDoesNotExistExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Requested question level does not exist", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = QuestionNotFoundException.class)
    public ResponseEntity<Object> questionNotFoundExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Question not found", HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(value = RequiredSubjectFieldNullException.class)
    public ResponseEntity<Object> requiredSubjectFieldNullExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Subject name and allowed-attempts cannot be null", HttpStatus.NOT_ACCEPTABLE, request);
    }

    @ExceptionHandler(value = NoMoreQuestionsForTheSubjectException.class)
    public ResponseEntity<Object> noMoreQuestionsForTheSubjectExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Can't find more question for the subject", HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(value = NoQuestionsExistForTheSubjectException.class)
    public ResponseEntity<Object> noQuestionsExistForTheSubjectExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Can't find question for the subject", HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(value = WrongSubjectRequestedException.class)
    public ResponseEntity<Object> wrongSubjectRequestedExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Wrong subject requested", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = TestAlreadyStartedException.class)
    public ResponseEntity<Object> testAlreadyStartedExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "The test has already started", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = SubjectNotSelectedException.class)
    public ResponseEntity<Object> subjectNotSelectedExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Select the subject first", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = TestNotStartedException.class)
    public ResponseEntity<Object> testNotStartedExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Kindly start the test first", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = UsernameAlreadyTakenException.class)
    public ResponseEntity<Object> usernameAlreadyTakenExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "This username has already been taken, kindly try another username",
                HttpStatus.NOT_ACCEPTABLE, request);
    }

    @ExceptionHandler(value = PreviousTestNotFinishedException.class)
    public ResponseEntity<Object> previousTestNotFinishedExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Kindly finish the previous test first", HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(value = InvalidStudentUsernameException.class)
    public ResponseEntity<Object> invalidStudentUsernameExceptionHandler(Exception ex, WebRequest request){
        return buildErrorResponse(ex, "Student username cannot be null or empty", HttpStatus.BAD_REQUEST, request);
    }

}
