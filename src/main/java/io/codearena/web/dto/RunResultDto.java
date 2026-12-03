package io.codearena.web.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RunResultDto {
    private boolean compiled;
    private List<String> compileErrors;
    private List<TestCaseResultDto> results;
    private int passed;
    private int total;
    private long elapsedMs;
}
