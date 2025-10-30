package com.example.mockincentiveservice;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class IncentiveController {

    @PostMapping("/incentive")
    public Map<String, Object> calculateIncentive(@RequestBody Map<String, Object> transaction) {
        // Return a fixed incentive amount
        return Map.of("incentive", 5.0);
    }
}