package com.cortex.governor.workload.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@RestController
@RequestMapping("/stress")
public class StressController {

    @GetMapping("/cpu")
    public Map<String, Object> stressCpu(
            @RequestParam(defaultValue = "30") int durationSeconds,
            @RequestParam(defaultValue = "2") int threads) throws Exception {

        ExecutorService pool = Executors.newFixedThreadPool(threads);
        List<Future<?>> futures = new ArrayList<>();
        long end = System.nanoTime() + durationSeconds * 1_000_000_000L;

        for (int i = 0; i < threads; i++) {
            futures.add(pool.submit(() -> {
                while (System.nanoTime() < end) {
                    Math.sqrt(Math.random());
                }
            }));
        }

        for (Future<?> future : futures) {
            future.get();
        }
        pool.shutdown();

        return Map.of(
                "status", "completed",
                "durationSeconds", durationSeconds,
                "threads", threads
        );
    }

    @GetMapping("/memory")
    public Map<String, Object> stressMemory(@RequestParam(defaultValue = "100") int megabytes) {
        List<byte[]> blocks = new ArrayList<>();
        for (int i = 0; i < megabytes; i++) {
            blocks.add(new byte[1024 * 1024]);
        }

        return Map.of(
                "status", "allocated",
                "megabytes", megabytes,
                "blocks", blocks.size()
        );
    }
}
