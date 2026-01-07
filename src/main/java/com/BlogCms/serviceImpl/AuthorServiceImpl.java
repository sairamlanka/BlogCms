package com.BlogCms.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.BlogCms.dto.request.AuthorUpdateRequest;
import com.BlogCms.dto.response.AuthorResponse;
import com.BlogCms.entity.Author;
import com.BlogCms.exception.ResourceNotFoundException;
import com.BlogCms.repository.AuthorRepository;
import com.BlogCms.service.AuthorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Override
    public AuthorResponse createAuthor(String name, String email, String phone) {

        Author author = Author.builder()
                .name(name)
                .email(email)
                .phone(phone)
                .active(true)
                .build();

        Author saved = authorRepository.save(author);

        return AuthorResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .build();
    }

    @Override
    public AuthorResponse getAuthorById(Long authorId) {

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Author not found with id " + authorId));

        return AuthorResponse.builder()
                .id(author.getId())
                .name(author.getName())
                .email(author.getEmail())
                .build();
    }

    @Override
    public List<AuthorResponse> getAllAuthors() {

        return authorRepository.findAll()
                .stream()
                .map(a -> AuthorResponse.builder()
                        .id(a.getId())
                        .name(a.getName())
                        .email(a.getEmail())
                        .build())
                .collect(Collectors.toList());
    }
    
    @Override
    public AuthorResponse updateAuthor(Long id, AuthorUpdateRequest request) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id: " + id)
                );

        if (request.getName() != null) {
            author.setName(request.getName());
        }
        if (request.getEmail() != null) {
            author.setEmail(request.getEmail());
        }
        if (request.getPhone() != null) {
            author.setPhone(request.getPhone());
        }

        Author updated = authorRepository.save(author);

        return AuthorResponse.builder()
                .id(updated.getId())
                .name(updated.getName())
                .email(updated.getEmail())
                .build();
    }
    
    @Override
    public void deleteAuthor(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id: " + id)
                );

        authorRepository.delete(author);
    }


}
