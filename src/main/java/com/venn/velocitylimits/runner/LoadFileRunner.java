package com.venn.velocitylimits.runner;

import com.venn.velocitylimits.service.LoadFileProcessorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LoadFileRunner implements CommandLineRunner {

    private final LoadFileProcessorService loadFileProcessorService;

    @Override
    public void run(String... args) {
        if (args.length < 2) {
            log.error("Usage: <input-file-path> <output-file-path>");
            throw new IllegalArgumentException("Missing input/output file path arguments");
        }

        String inputFile = args[0];
        String outputFile = args[1];

        log.info("Starting file processing. inputFile={}, outputFile={}", inputFile, outputFile);
        loadFileProcessorService.processFile(inputFile, outputFile);
        log.info("Finished file processing.");
    }
}