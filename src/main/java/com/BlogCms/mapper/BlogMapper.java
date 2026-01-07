package com.BlogCms.mapper;

import org.springframework.stereotype.Component;

import com.BlogCms.dto.response.BlogResponse;
import com.BlogCms.dto.response.CategoryResponse;
import com.BlogCms.entity.Blog;
import com.BlogCms.entity.Category;

@Component
public class BlogMapper {

    public BlogResponse toResponse(Blog blog) {

        if (blog == null) {
            return null;
        }

        Category category = blog.getCategory();

        return BlogResponse.builder()
                .id(blog.getId())
                .title(blog.getTitle())
                .content(blog.getContent())
                .published(blog.getPublished())
                .createdAt(blog.getCreatedAt())
                .updatedAt(blog.getUpdatedAt())
                .authorId(blog.getAuthor().getId())
                .authorName(blog.getAuthor().getName())
                .category(
                        CategoryResponse.builder()
                                .id(category.getId())
                                .name(category.getName())
                                .build()
                )
                .build();
    }
}
