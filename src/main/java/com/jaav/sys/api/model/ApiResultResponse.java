package com.jaav.sys.api.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder(toBuilder = true)
public class ApiResultResponse {

    private String statusCode;
    private String comment;

}
