package com.jaav.sys.api.service.impl;

import com.jaav.sys.api.model.ApiResultResponse;
import com.jaav.sys.api.service.ApiResultService;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@ApplicationScoped
public class ApiResultServiceImpl implements ApiResultService {

    @Override
    public ApiResultResponse getApiResult(String comment) {
        return ApiResultResponse.builder()
                .statusCode("OK")
                .comment(comment)
                .build();
    }
}
