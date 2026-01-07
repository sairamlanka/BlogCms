package com.BlogCms.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.BlogCms.dto.request.AuthorUpdateRequest;
import com.BlogCms.dto.response.ApiResponse;
import com.BlogCms.dto.response.AuthorResponse;
import com.BlogCms.service.AuthorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<ApiResponse<AuthorResponse>> createAuthor(
    		@RequestParam(name = "name") String name,
            @RequestParam(name = "email") String email,
            @RequestParam(name = "phone", required = false) String phone) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Author created successfully",
                        authorService.createAuthor(name, email, phone)
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorResponse>> getAuthorById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Author fetched successfully",
                        authorService.getAuthorById(id)
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AuthorResponse>>> getAllAuthors() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Authors fetched successfully",
                        authorService.getAllAuthors()
                )
        );
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorResponse>> updateAuthor(
            @PathVariable("id") Long id,
            @RequestBody AuthorUpdateRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Author updated successfully",
                        authorService.updateAuthor(id, request)
                )
        );
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAuthor(
            @PathVariable("id") Long id) {

        authorService.deleteAuthor(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Author deleted successfully",
                        null
                )
        );
    }

}
