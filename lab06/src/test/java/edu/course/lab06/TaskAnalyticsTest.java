
package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TaskAnalyticsTest {

    private List<ProjectTask> createTasks() {
        return List.of(
                new ProjectTask("T3", "Database", "Backend", 5, TaskStatus.DONE),
                new ProjectTask("T1", "Interface", "Frontend", 2, TaskStatus.TODO),
                new ProjectTask("T2", "API", "Backend", 3, TaskStatus.IN_PROGRESS),
                new ProjectTask("T4", "Testing", "Testing", 2, TaskStatus.TODO)
        );
    }

    @Test
    void shouldCountTasksByStatus() {
        Map<TaskStatus, Integer> result =
                TaskAnalytics.countByStatus(createTasks());

        assertEquals(2, result.get(TaskStatus.TODO));
        assertEquals(1, result.get(TaskStatus.IN_PROGRESS));
        assertEquals(1, result.get(TaskStatus.DONE));
    }

    @Test
    void shouldReturnUniqueCategories() {
        Set<String> result =
                TaskAnalytics.uniqueCategories(createTasks());

        assertEquals(Set.of("Backend", "Frontend", "Testing"), result);
    }

    @Test
    void shouldSortByEffortAndId() {
        List<ProjectTask> tasks = createTasks();

        List<ProjectTask> result =
                TaskAnalytics.sortByEffort(tasks);

        assertEquals(List.of("T1", "T4", "T2", "T3"),
                result.stream().map(ProjectTask::getId).toList());

        assertEquals("T3", tasks.get(0).getId());
    }
}
