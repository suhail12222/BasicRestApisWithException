package com.SpringbootStating.starting.advices;

import com.SpringbootStating.starting.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/**
 * [we will handle all the exception occuring in our code]
 * @RestControllerAdvice is the annotaion which defines spring boot that if exception occurs
 * @ResstControllerAdvice annotation is used to decleare a class as the exception class for the all controller methods
 *
 * */
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * @ExceptionHandler is the Annotaon to declear a method as throwing exception
     * which throws an NoSuchElementException object
     * We take ResponseEntity takes only String but we can pass also the object here
     * and this method catches the object of the exception]
     * and then we return new entutyResponse with parameters of passing mesage and status code isnt found as Httptatus.NOT_FOUND IT TAKES THESE PARAMETERS.
     *
     *
     * */
    /**
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String>noSuchResourcesFound(NoSuchElementException exception){
        return new ResponseEntity<>("Resource not found", HttpStatus.NOT_FOUND);
    }
**/

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError>noSuchElementFound(ResourceNotFoundException exception){
        ApiError apiError=ApiError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build();
        return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);

    }

    //for different types of exception we get like internal serer error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleInternalServerError(Exception e){
        ApiError apiError=ApiError.builder().status(HttpStatus.INTERNAL_SERVER_ERROR).message(e.getMessage()).build();
        return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    // for method not vaild exception
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleInputValidationErrors(MethodArgumentNotValidException exception){
        List<String> errors=exception.getBindingResult().getAllErrors().stream().map(error ->error.getDefaultMessage()).collect(Collectors.toList());
            ApiError apiError=ApiError.builder().status(HttpStatus.BAD_REQUEST).message(errors.toString()).build();

   return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
    }
}
