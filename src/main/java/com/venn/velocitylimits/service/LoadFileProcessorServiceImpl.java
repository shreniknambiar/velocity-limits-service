package com.venn.velocitylimits.service;

import com.venn.velocitylimits.dto.LoadRequestDTO;
import com.venn.velocitylimits.dto.LoadResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoadFileProcessorServiceImpl implements LoadFileProcessorService {
    private final ObjectMapper objectMapper;
    private final LimitService limitService;

    @Override
    public void processFile(String inputFilePath, String outputFilePath) {
        Path inputPath = Path.of(inputFilePath);
        Path outputPath = Path.of(outputFilePath);

        try (BufferedReader reader = Files.newBufferedReader(inputPath);
             BufferedWriter writer = Files.newBufferedWriter(outputPath)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                try {
                    LoadRequestDTO request = objectMapper.readValue(line, LoadRequestDTO.class);
                    LoadResponseDTO response = limitService.processLoad(request);

                    writer.write(objectMapper.writeValueAsString(response));
                    writer.newLine();
                } catch (Exception e) {
                    log.error("Failed to process line {}. Content={}", lineNumber, line, e);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to process input file", e);
        }
    }
}
