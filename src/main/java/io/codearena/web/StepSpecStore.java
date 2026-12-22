package io.codearena.web;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Собирает StepSpec всех Java-задач из пакетов StepSpecs01..StepSpecs17. */
final class StepSpecStore {

    private static final Map<String, List<StepSpec>> SPECS = new LinkedHashMap<>();

    static {
        StepSpecs01.register(SPECS);
        StepSpecs02.register(SPECS);
        StepSpecs03.register(SPECS);
        StepSpecs04.register(SPECS);
        StepSpecs05.register(SPECS);
        StepSpecs06.register(SPECS);
        StepSpecs07.register(SPECS);
        StepSpecs08.register(SPECS);
        StepSpecs09.register(SPECS);
        StepSpecs10.register(SPECS);
        StepSpecs11.register(SPECS);
        StepSpecs12.register(SPECS);
        StepSpecs13.register(SPECS);
        StepSpecs14.register(SPECS);
        StepSpecs15.register(SPECS);
        StepSpecs16.register(SPECS);
        StepSpecs17.register(SPECS);
        StepSpecs18.register(SPECS);
        StepSpecs19.register(SPECS);
        StepSpecs20.register(SPECS);
        StepSpecs21.register(SPECS);
        StepSpecs22.register(SPECS);
    }

    private StepSpecStore() {
    }

    static void register(Map<String, List<StepSpec>> target, String taskId, List<StepSpec> specs) {
        target.put(taskId, specs);
    }

    static Map<String, List<StepSpec>> all() {
        return SPECS;
    }

    static List<StepSpec> forTask(String taskId) {
        return SPECS.get(taskId);
    }
}
