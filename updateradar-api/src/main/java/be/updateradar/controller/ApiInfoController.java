package be.updateradar.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class ApiInfoController {

    @GetMapping("/info")
    public Map<String, String> getApiInfo() {
        return Map.of(
                "application", "UpdateRadar",
                "status", "UP",
                "message", "API is running");

    }
}
