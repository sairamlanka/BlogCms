package com.BlogCms.service;

import java.util.List;

import com.BlogCms.dto.request.BlogCreateRequest;
import com.BlogCms.dto.request.BlogUpdateRequest;
import com.BlogCms.dto.response.BlogResponse;

public interface BlogService {

    BlogResponse createBlog(BlogCreateRequest request);

    BlogResponse getBlogById(Long blogId);

    List<BlogResponse> getAllBlogs();

    List<BlogResponse> getPublishedBlogs();

    BlogResponse updateBlog(Long blogId, BlogUpdateRequest request);

    void deleteBlog(Long blogId);
}
