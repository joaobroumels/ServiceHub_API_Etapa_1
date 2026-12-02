package com.servicehub.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
public class InfoController {
    @GetMapping("/api/v1/info")
    public Map<String,String> info() {
        return Map.of("status","OK","name","ServiceHub","version","1.0.0");
    }
}
