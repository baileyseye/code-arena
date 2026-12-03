package io.codearena.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestCaseResultDto {
    private String name;
    private String input;
    private String expected;
    private String actual;
    private boolean passed;
    private String error;
    private long elapsedMs;
}