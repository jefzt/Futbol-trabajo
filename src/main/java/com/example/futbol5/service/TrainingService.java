package com.example.futbol5.service;

import com.example.futbol5.dto.*;
import com.example.futbol5.entity.PlayerTraining;
import com.example.futbol5.repository.PlayerTrainingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingService {

    private static final int STARTERS_COUNT = 5;
    private static final double SHOOTING_WEIGHT = 0.20;
    private static final double SPEED_WEIGHT = 0.30;
    private static final double PASSES_WEIGHT = 0.50;

    private final PlayerTrainingRepository playerTrainingRepository;

    public MessageResponseDto registerTraining(TrainingRequestDto request) {
        for (PlayerTrainingRequestDto playerDto : request.getPlayers()) {
            double score = (playerDto.getShootingPower() * SHOOTING_WEIGHT)
                    + (playerDto.getSpeed() * SPEED_WEIGHT)
                    + (playerDto.getEffectivePasses() * PASSES_WEIGHT);

            PlayerTraining player = new PlayerTraining();
            player.setPlayerName(playerDto.getPlayerName());
            player.setTrainingNumber(request.getTrainingNumber());
            player.setShootingPower(playerDto.getShootingPower());
            player.setSpeed(playerDto.getSpeed());
            player.setEffectivePasses(playerDto.getEffectivePasses());
            player.setScore(score);

            playerTrainingRepository.save(player);
        }

        return new MessageResponseDto("Entrenamiento " + request.getTrainingNumber() + " registrado exitosamente.");
    }

    public StarterTeamResponseDto getStarterTeam() {
        StarterTeamResponseDto response = new StarterTeamResponseDto();

        List<PlayerTraining> t1 = playerTrainingRepository.findByTrainingNumber(1);
        List<PlayerTraining> t2 = playerTrainingRepository.findByTrainingNumber(2);
        List<PlayerTraining> t3 = playerTrainingRepository.findByTrainingNumber(3);

        if (t1.isEmpty() || t2.isEmpty() || t3.isEmpty()) {
            response.setMessage("No hay suficiente informacion. Se requieren 3 entrenamientos.");
            return response;
        }

        List<PlayerTraining> all = playerTrainingRepository.findAll();

        List<String> names = new ArrayList<>();
        for (PlayerTraining p : all) {
            if (!names.contains(p.getPlayerName())) {
                names.add(p.getPlayerName());
            }
        }

        List<PlayerResultResponseDto> results = new ArrayList<>();
        for (String name : names) {
            double total = 0.0;
            int count = 0;

            for (PlayerTraining p : all) {
                if (p.getPlayerName().equals(name)) {
                    total += p.getScore();
                    count++;
                }
            }

            PlayerResultResponseDto result = new PlayerResultResponseDto();
            result.setPlayerName(name);
            result.setScore(Math.round((total / count) * 100.0) / 100.0);
            results.add(result);
        }

        for (int i = 0; i < results.size(); i++) {
            for (int j = 0; j < results.size() - 1; j++) {
                PlayerResultResponseDto current = results.get(j);
                PlayerResultResponseDto next = results.get(j + 1);
                if (current.getScore() < next.getScore()) {
                    results.set(j, next);
                    results.set(j + 1, current);
                }
            }
        }

        List<PlayerResultResponseDto> starters = new ArrayList<>();
        for (int i = 0; i < STARTERS_COUNT && i < results.size(); i++) {
            starters.add(results.get(i));
        }

        response.setMessage("Equipo titular generado exitosamente.");
        response.setStarters(starters);
        return response;
    }
}