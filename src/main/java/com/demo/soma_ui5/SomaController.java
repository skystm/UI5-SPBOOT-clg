package com.demo.soma_ui5;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class SomaController {

    // O endereço http://localhost:8080/api/sum
    @GetMapping("/api/sum")
    public Map<String, Integer> calculateSum(@RequestParam int n1, @RequestParam int n2) {
        int sum = n1 + n2;
        // Retorna {"result": X} 
        return Map.of("result", sum);
    }
}