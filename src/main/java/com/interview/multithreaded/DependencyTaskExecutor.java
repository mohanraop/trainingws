package com.interview.multithreaded;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Given a Task with list of its dependencies and execute method. Run the task such that dependencies are executed first.
 * You are given x number of threads. Increase parallelism as much as possible.
 *
 * Solution: build one {@link CompletableFuture} per task (memoized by name) that starts as soon as
 * {@code allOf(its dependencies)} completes. Independent tasks therefore run in parallel on the pool.
 * Building the graph is O(V + E); dependency cycles are rejected.
 */
public class DependencyTaskExecutor {

    /** Only touched by the scheduling thread while the graph is built. */
    private final Map<String, CompletableFuture<Void>> taskTracker = new HashMap<>();

    void scheduleTask(List<Task> tasks, int threads) {
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        CompletableFuture<Void> all;
        try {
            Set<String> inProgress = new HashSet<>();
            all = CompletableFuture.allOf(tasks.stream()
                    .map(task -> scheduleTaskUtil(task, executor, inProgress))
                    .toArray(CompletableFuture[]::new));
        } catch (RuntimeException e) {
            executor.shutdownNow();
            throw e;
        }
        // shut the pool down whether the tasks succeed or one of them fails, so its threads do not leak
        all.whenComplete((ignored, error) -> {
            if (error != null) {
                System.out.println("A task failed: " + error);
            } else {
                System.out.println("All tasks done. Closing executor");
            }
            executor.shutdown();
        });
    }

    private CompletableFuture<Void> scheduleTaskUtil(Task task, Executor executor, Set<String> inProgress) {
        CompletableFuture<Void> existing = taskTracker.get(task.name());
        if (existing != null) {
            return existing;
        }
        if (!inProgress.add(task.name())) {
            throw new IllegalArgumentException("Dependency cycle detected at task " + task.name());
        }
        CompletableFuture<?>[] upstream = task.dependencies().stream()
                .map(dependency -> scheduleTaskUtil(dependency, executor, inProgress))
                .toArray(CompletableFuture[]::new);
        CompletableFuture<Void> future = CompletableFuture.allOf(upstream).thenRunAsync(task::execute, executor);
        inProgress.remove(task.name());
        taskTracker.put(task.name(), future);
        return future;
    }

    public static void main(String[] args) {
        DependencyTaskExecutor taskExecutor = new DependencyTaskExecutor();
        SimpleSleepTask a = new SimpleSleepTask("a", 2000);
        SimpleSleepTask b = new SimpleSleepTask("b", 4000);
        SimpleSleepTask c = new SimpleSleepTask("c", 6000);
        SimpleSleepTask d = new SimpleSleepTask("d", 3000);
        SimpleSleepTask x = new SimpleSleepTask("x", 4000);
        SimpleSleepTask y = new SimpleSleepTask("y", 6000);
        SimpleSleepTask z = new SimpleSleepTask("z", 3000);

        d.addDependency(b);
        d.addDependency(c);
        c.addDependency(a);
        b.addDependency(a);
        x.addDependency(y);
        x.addDependency(z);
        y.addDependency(a);
        taskExecutor.scheduleTask(List.of(a, b, c, d, x, y, z), 4);
    }
}

interface Task {
    String name();
    List<Task> dependencies();
    void execute();
}

class SimpleSleepTask implements Task {
    private final String name;
    private final int sleepTimeInMillis;
    private final List<Task> dependencies = new ArrayList<>();

    SimpleSleepTask(String name, int sleepTimeInMillis) {
        this.name = name;
        this.sleepTimeInMillis = sleepTimeInMillis;
    }

    void addDependency(Task task) {
        dependencies.add(task);
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public List<Task> dependencies() {
        return dependencies;
    }

    @Override
    public void execute() {
        try {
            System.out.println("Starting sleep for task " + name);
            Thread.sleep(sleepTimeInMillis);
            System.out.println("Ending sleep for task " + name);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Task " + name + " was interrupted");
        }
    }
}
