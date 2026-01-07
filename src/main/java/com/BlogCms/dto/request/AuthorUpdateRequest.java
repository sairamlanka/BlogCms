package com.BlogCms.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthorUpdateRequest {

    private String name;
    private String email;
    private String phone;
}
