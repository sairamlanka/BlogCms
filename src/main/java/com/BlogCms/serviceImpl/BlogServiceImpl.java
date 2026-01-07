package com.BlogCms.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.BlogCms.dto.request.BlogCreateRequest;
import com.BlogCms.dto.request.BlogUpdateRequest;
import com.BlogCms.dto.response.BlogResponse;
import com.BlogCms.entity.Author;
import com.BlogCms.entity.Blog;
import com.BlogCms.entity.Category;
import com.BlogCms.exception.ResourceNotFoundException;
import com.BlogCms.mapper.BlogMapper;
import com.BlogCms.repository.AuthorRepository;
import com.BlogCms.repository.BlogRepository;
import com.BlogCms.repository.CategoryRepository;
import com.BlogCms.service.BlogService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BlogServiceImpl implements BlogService {

    private final BlogRepository blogRepository;
    private final CategoryRepository categoryRepository;
    private final AuthorRepository authorRepository;
    private final BlogMapper blogMapper;

    @Override
    public BlogResponse createBlog(BlogCreateRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id " + request.getCategoryId()));

        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Author not found with id " + request.getAuthorId()));

        Blog blog = Blog.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .category(category)
                .author(author)
                .published(request.getPublished())
                .build();

        Blog savedBlog = blogRepository.save(blog);

        return blogMapper.toResponse(savedBlog);
    }

    @Override
    @Transactional(readOnly = true)
    public BlogResponse getBlogById(Long blogId) {

        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Blog not found with id " + blogId));

        return blogMapper.toResponse(blog);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BlogResponse> getAllBlogs() {

        return blogRepository.findAll()
                .stream()
                .map(blogMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BlogResponse> getPublishedBlogs() {

        return blogRepository.findByPublishedTrue()
                .stream()
                .map(blogMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public BlogResponse updateBlog(Long blogId, BlogUpdateRequest request) {

        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Blog not found with id " + blogId));

        blog.setTitle(request.getTitle());
        blog.setContent(request.getContent());
        blog.setPublished(request.getPublished());

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Category not found with id " + request.getCategoryId()));
            blog.setCategory(category);
        }

        return blogMapper.toResponse(blog);
    }

    @Override
    public void deleteBlog(Long blogId) {

        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Blog not found with id " + blogId));

        blogRepository.delete(blog);
    }
}
