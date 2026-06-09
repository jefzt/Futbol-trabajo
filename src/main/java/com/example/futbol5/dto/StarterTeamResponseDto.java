package com.example.futbol5.dto;

import java.util.List;

import lombok.Data;

@Data
public class StarterTeamResponseDto {

    private String message;

    private List<PlayerResultResponseDto> starters;
}