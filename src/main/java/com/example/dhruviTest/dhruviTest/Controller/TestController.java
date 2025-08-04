package com.example.dhruviTest.dhruviTest.Controller;

import com.example.dhruviTest.dhruviTest.ApiResponse.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("getAllTestName")
    public ResponseEntity<?> getTestName(HttpServletRequest request)
    {
        return new ResponseEntity<>(new ApiResponse(HttpServletResponse.SC_OK, HttpStatus.ACCEPTED,null,"helllo",request.getServletPath()),HttpStatus.ACCEPTED );
    }
}
