package com.BlogCms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BlogCms.entity.Blog;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {

    // Find all published blogs
    List<Blog> findByPublishedTrue();

    // Find blogs by category id
    List<Blog> findByCategoryId(Long categoryId);

    // Find blogs by author id
    List<Blog> findByAuthorId(Long authorId);
}
