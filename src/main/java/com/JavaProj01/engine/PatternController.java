package com.JavaProj01.engine;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin            //./mvnw spring-boot:run
public class PatternController {

    @PostMapping("/predict")
    public Map<String, Object> predict(@RequestBody Map<String, String> body) {

        String input = body.get("sequence");

        PatternEngine engine = new PatternEngine();

        return engine.analyze(input);
    }
}