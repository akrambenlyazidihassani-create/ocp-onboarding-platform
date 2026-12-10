package com.ocp.onboarding.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/onboarding")
public class OnboardingController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "ocp-onboarding-platform");
    }

    @GetMapping("/checklist")
    public List<Map<String, Object>> defaultChecklist() {
        return List.of(
            Map.of("step", 1, "title", "HR Administrative File", "required", true),
            Map.of("step", 2, "title", "IT Account & Badge Provisioning", "required", true),
            Map.of("step", 3, "title", "Mentor Assignment & Kickoff", "required", true),
            Map.of("step", 4, "title", "Mid-Term Deliverable Review", "required", true)
        );
    }
}
