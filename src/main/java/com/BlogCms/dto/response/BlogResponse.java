package com.BlogCms.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlogResponse {

    private Long id;
    private String title;
    private String content;

    private CategoryResponse category;

    private Long authorId;
    private String authorName;

    private Boolean published;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
