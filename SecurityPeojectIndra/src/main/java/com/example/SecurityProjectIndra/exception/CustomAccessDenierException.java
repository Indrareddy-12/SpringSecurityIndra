package com.example.SecurityProjectIndra.exception;

import com.example.SecurityProjectIndra.dto.ErrorResponseDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAccessDenierException implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        ErrorResponseDto errorResponseDto=new ErrorResponseDto("AccessDenied",403, request.getRequestURI(),"Oops ! You don't have permission to access");

        ObjectMapper objectMapper=new ObjectMapper();
        String json= objectMapper.writeValueAsString(errorResponseDto);
        response.getWriter().write(json);

    }
}
