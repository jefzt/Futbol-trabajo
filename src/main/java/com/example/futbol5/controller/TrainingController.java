package com.example.futbol5.controller;

import com.example.futbol5.dto.*;
import com.example.futbol5.service.TrainingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trainings")
@RequiredArgsConstructor
public class TrainingController {

    private final TrainingService trainingService;

    @PostMapping("/register")
    public ResponseEntity<MessageResponseDto> registerTraining(
            @Valid @RequestBody TrainingRequestDto request) {
        try {
            MessageResponseDto response = trainingService.registerTraining(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @GetMapping("/starter-team")
    public ResponseEntity<StarterTeamResponseDto> getStarterTeam() {
        try {
            StarterTeamResponseDto response = trainingService.getStarterTeam();
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}