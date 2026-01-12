package com.java.demo.twentyfive.controller;

import com.java.demo.twentyfive.model.FeatureResponse;
import com.java.demo.twentyfive.service.StreamGathererService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/java25/demo")
public class StreamGathererController {

    private final StreamGathererService gathererService;

    @GetMapping
    public FeatureResponse getJava25Demo() {
        return gathererService.generateDemoResponse();
    }
}
