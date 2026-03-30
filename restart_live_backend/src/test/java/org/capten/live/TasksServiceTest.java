package org.capten.live;

import org.capten.live.service.ITasksService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TasksService
 */
@SpringBootTest
public class TasksServiceTest {

    @Autowired
    private ITasksService tasksService;

    @Test
    public void testContextLoads() {
        // Basic context load test
        assertNotNull(tasksService);
    }

    @Test
    public void testGetById_NonExistent() {
        // Test getting non-existent task
        var result = tasksService.getById(-1);
        assertNull(result);
    }

    @Test
    public void testRemove_NonExistent() {
        // Test removing non-existent task
        boolean result = tasksService.removeById(-1);
        assertFalse(result);
    }
}
