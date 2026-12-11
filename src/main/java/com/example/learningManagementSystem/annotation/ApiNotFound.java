package com.example.learningManagementSystem.annotation;

import com.example.learningManagementSystem.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@ApiResponse(
        responseCode = "404",
        description = "Entity or related entity not found",
        content = @Content(
                schema = @Schema(
                        implementation = ErrorResponse.class
                )
        )
)
public @interface ApiNotFound {
}