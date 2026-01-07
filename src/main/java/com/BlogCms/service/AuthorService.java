package com.BlogCms.service;

import java.util.List;

import com.BlogCms.dto.request.AuthorUpdateRequest;
import com.BlogCms.dto.response.AuthorResponse;

public interface AuthorService {

    AuthorResponse createAuthor(String name, String email, String phone);

    AuthorResponse getAuthorById(Long authorId);

    List<AuthorResponse> getAllAuthors();
    
    AuthorResponse updateAuthor(Long id, AuthorUpdateRequest request);
    
    void deleteAuthor(Long id);
}
