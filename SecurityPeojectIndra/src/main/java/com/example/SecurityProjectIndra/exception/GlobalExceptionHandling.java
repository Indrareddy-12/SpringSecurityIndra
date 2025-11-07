package com.example.SecurityProjectIndra.exception;

import com.example.SecurityProjectIndra.dto.ErrorResponseDto;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {


      @ExceptionHandler(BadCredentialsException.class)
//    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponseDto> handleUserNameNotFoundException(BadCredentialsException ex, HttpServletRequest request){

        return new ResponseEntity<>(new ErrorResponseDto("Bad Credentials",403, request.getRequestURI().toString(),
                "Oops You Entered Wrong Credentials"), HttpStatus.FORBIDDEN);

    }
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErrorResponseDto> handleIllegalStateExc(IllegalStateException ex,HttpServletRequest request){

        return new ResponseEntity<>(
                new ErrorResponseDto("IllegalState Exception",403, request.getRequestURI(),"Something went Wrong !!!"),HttpStatus.FORBIDDEN
        );

    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> handleIllegalArgument(IllegalArgumentException ex,HttpServletRequest request){
          ErrorResponseDto dto=new ErrorResponseDto();
          dto.setErrorType("Illegal argument");
          dto.setMessage("vfvfgfgfg");
          dto.setStatusCode(403);
          dto.setUrlPath(request.getRequestURI());
          return new ResponseEntity<>(dto, HttpStatus.FORBIDDEN);
    }
    @ExceptionHandler(com.example.SecurityProjectIndra.exception.MalformedJwtException.class)
    public ResponseEntity<ErrorResponseDto> handleMalformedJwtException(MalformedJwtException ex,HttpServletRequest request){
          ErrorResponseDto dto=new ErrorResponseDto();
          dto.setErrorType("Malformed url");
          dto.setMessage("vfvfgfgfg");
          dto.setStatusCode(403);
          dto.setUrlPath(request.getRequestURI());
          return new ResponseEntity<>(dto, HttpStatus.FORBIDDEN);
    }

}
