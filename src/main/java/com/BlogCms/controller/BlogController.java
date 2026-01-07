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
import org.springframework.web.bind.annotation.RestController;

import com.BlogCms.dto.request.BlogCreateRequest;
import com.BlogCms.dto.request.BlogUpdateRequest;
import com.BlogCms.dto.response.ApiResponse;
import com.BlogCms.dto.response.BlogResponse;
import com.BlogCms.service.BlogService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/blogs")
@RequiredArgsConstructor
public class BlogController {

    private final BlogService blogService;

    @PostMapping
    public ResponseEntity<ApiResponse<BlogResponse>> createBlog(
            @Valid @RequestBody BlogCreateRequest request) {

        BlogResponse response = blogService.createBlog(request);
        return ResponseEntity.ok(
                ApiResponse.success("Blog created successfully", response)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BlogResponse>> getBlogById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(
                ApiResponse.success("Blog fetched successfully",
                        blogService.getBlogById(id))
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BlogResponse>>> getAllBlogs() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Blogs fetched successfully",
                        blogService.getAllBlogs()
                )
        );
    }

    @GetMapping("/published")
    public ResponseEntity<ApiResponse<List<BlogResponse>>> getPublishedBlogs() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Published blogs fetched successfully",
                        blogService.getPublishedBlogs()
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BlogResponse>> updateBlog(
            @PathVariable("id") Long id,
            @Valid @RequestBody BlogUpdateRequest request) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Blog updated successfully",
                        blogService.updateBlog(id, request)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteBlog(
            @PathVariable("id") Long id) {

        blogService.deleteBlog(id);
        return ResponseEntity.ok(
                ApiResponse.success("Blog deleted successfully", null)
        );
    }
}
