package io.codearena.web;

import io.codearena.web.dto.RunResultDto;
import io.codearena.web.dto.TaskDef;
import org.springframework.stereotype.Service;

/** Выбирает исполнителя задачи по языку: Java-компилятор или PostgreSQL. */
@Service
public class TaskRunner {

    private final CompileService compileService;
    private final SqlExecutor sqlExecutor;
    private final SpringValidator springValidator;

    public TaskRunner(CompileService compileService, SqlExecutor sqlExecutor, SpringValidator springValidator) {
        this.compileService = compileService;
        this.sqlExecutor = sqlExecutor;
        this.springValidator = springValidator;
    }

    public RunResultDto runTask(TaskDef task, String code) {
        if ("sql".equalsIgnoreCase(task.getLanguage())) {
            return sqlExecutor.runTask(task, code);
        }
        if ("spring".equalsIgnoreCase(task.getLanguage())) {
            return springValidator.runTask(task, code);
        }
        return compileService.runTask(task, code);
    }
}
