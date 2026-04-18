package com.JavaProj01.engine;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin            //./mvnw spring-boot:run
public class PatternController {

    @PostMapping("/predict")
    public Map<String, Object> predict(@RequestBody Map<String, String> body) {

        String input = body.get("sequence");

        // ── NAME DETECTION ────────────────────────────────────────────
        // If the input contains only letters and spaces (no digits or commas)
        // treat it as a name and return a friendly greeting.
        if (input != null && input.trim().matches("[A-Za-z][A-Za-z\\s]{0,48}")) {
            String name = capitalize(input.trim());
            Map<String, Object> greeting = new LinkedHashMap<>();
            greeting.put("pattern",    "Name Detected");
            greeting.put("message",    "Hello " + name + " Welcome, Give me a Pattern to Help you");
            greeting.put("name",       name);
            greeting.put("nextValues", new ArrayList<>());
            greeting.put("confidence", "100%");
            return greeting;
        }
        // ─────────────────────────────────────────────────────────────

        PatternEngine engine = new PatternEngine();
        return engine.analyze(input);
    }

    /** Capitalises the first letter of every word in the name. */
    private String capitalize(String s) {
        String[] words = s.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(Character.toUpperCase(w.charAt(0)));
            sb.append(w.substring(1).toLowerCase());
        }
        return sb.toString();
    }
}