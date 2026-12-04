package org.example.java_gyak_spring_beadando.config;

import org.example.java_gyak_spring_beadando.entity.Gep;
import org.example.java_gyak_spring_beadando.entity.Oprendszer;
import org.example.java_gyak_spring_beadando.entity.Processzor;
import org.example.java_gyak_spring_beadando.repository.GepRepository;
import org.example.java_gyak_spring_beadando.repository.OprendszerRepository;
import org.example.java_gyak_spring_beadando.repository.ProcesszorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class NotebookDataLoaderConfig {

    @Bean
    CommandLineRunner loadNotebookData(
            OprendszerRepository oprendszerRepo,
            ProcesszorRepository processzorRepo,
            GepRepository gepRepo) {
        return args -> {
            if (oprendszerRepo.count() == 0) {
                List<String> lines = readResourceLines("data/oprendszer.txt");
                for (int i = 1; i < lines.size(); i++) {
                    String line = lines.get(i);
                    if (line.isBlank()) continue;
                    String[] c = line.split("\t", -1);

                    Oprendszer op = new Oprendszer();
                    op.setId(Long.parseLong(c[0].trim()));
                    op.setNev(c[1].trim());
                    oprendszerRepo.save(op);
                }
            }

            if (processzorRepo.count() == 0) {
                List<String> lines = readResourceLines("data/processzor.txt");
                for (int i = 1; i < lines.size(); i++) {
                    String line = lines.get(i);
                    if (line.isBlank()) continue;
                    String[] c = line.split("\t", -1);

                    Processzor p = new Processzor();
                    p.setId(Long.parseLong(c[0].trim()));
                    p.setGyarto(c[1].trim());
                    p.setTipus(c[2].trim());
                    processzorRepo.save(p);
                }
            }

            if (gepRepo.count() == 0) {
                List<String> lines = readResourceLines("data/gep.txt");
                for (int i = 1; i < lines.size(); i++) {
                    String line = lines.get(i);
                    if (line.isBlank()) continue;
                    String[] c = line.split("\t", -1);

                    Long procId = parseNullableLong(c, 7);
                    Long opId = parseNullableLong(c, 8);

                    Gep g = new Gep();
                    g.setGyarto(c[0].trim());
                    g.setTipus(c[1].trim());
                    g.setKijelzo(Double.parseDouble(c[2].trim().replace(",", ".")));
                    g.setMemoria(Integer.parseInt(c[3].trim()));
                    g.setMerevlemez(Integer.parseInt(c[4].trim()));
                    g.setVideovezerlo(c[5].trim());
                    g.setAr(Integer.parseInt(c[6].trim()));
                    g.setProcesszor(procId != null ? processzorRepo.findById(procId).orElse(null) : null);
                    g.setOprendszer(opId != null ? oprendszerRepo.findById(opId).orElse(null) : null);
                    g.setDb(Integer.parseInt(c[9].trim()));
                    gepRepo.save(g);
                }
            }
        };
    }

    private List<String> readResourceLines(String path) throws Exception {
        ClassPathResource resource = new ClassPathResource(path);
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }

    private Long parseNullableLong(String[] cols, int index) {
        if (index >= cols.length) return null;
        String val = cols[index].trim();
        if (val.isEmpty()) return null;
        return Long.parseLong(val);
    }
}