
package edu.course.lab06;

import java.util.*;

public class TaskAnalytics {

    // Количество задач по статусам
    public static Map<TaskStatus, Integer> countByStatus(
            List<ProjectTask> tasks) {

        Map<TaskStatus, Integer> result = new HashMap<>();

        for (ProjectTask task : tasks) {
            TaskStatus status = task.getStatus();

            result.put(status, result.getOrDefault(status, 0) + 1);
        }

        return result;
    }

    // Уникальные категории
    public static Set<String> uniqueCategories(
            List<ProjectTask> tasks) {

        Set<String> result = new HashSet<>();

        for (ProjectTask task : tasks) {
            result.add(task.getCategory());
        }

        return result;
    }

    // Сортировка по часам, затем по идентификатору
    public static List<ProjectTask> sortByEffort(
            List<ProjectTask> tasks) {

        List<ProjectTask> result = new ArrayList<>(tasks);

        result.sort(
                Comparator.comparingInt(ProjectTask::getEstimatedHours)
                        .thenComparing(ProjectTask::getId)
        );

        return result;
    }
}
