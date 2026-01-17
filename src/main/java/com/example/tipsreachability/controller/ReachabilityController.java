package com.example.tipsreachability.controller;

import com.example.tipsreachability.dto.ReachabilityRequest;
import com.example.tipsreachability.dto.ReachabilityResponse;
import com.example.tipsreachability.service.TipsReachabilityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reachability")
@RequiredArgsConstructor
@Slf4j
public class ReachabilityController {

    private final TipsReachabilityService tipsReachabilityService;

    @PostMapping
    public ResponseEntity<ReachabilityResponse> checkReachability(
            @Valid @RequestBody ReachabilityRequest request) {
        log.info("Received reachability check request");

        ReachabilityResponse response = tipsReachabilityService.checkReachability(request.getIban());

        return ResponseEntity.ok(response);
    }
}
