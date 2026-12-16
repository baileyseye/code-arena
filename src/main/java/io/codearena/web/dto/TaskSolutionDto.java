package io.codearena.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Разбор задачи, который открывается после решения или по явному запросу.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskSolutionDto {
    private String id;
    private String code;
    private String technique;
    private String complexity;
    private String explanation;
    private String alternative;
}
