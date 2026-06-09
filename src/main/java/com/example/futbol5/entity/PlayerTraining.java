package com.example.futbol5.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "player_trainings")
@Data
public class PlayerTraining {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "player_name")
    private String playerName;

    @Column(name = "training_number")
    private Integer trainingNumber;

    @Column(name = "shooting_power")
    private Double shootingPower;

    @Column(name = "speed")
    private Double speed;

    @Column(name = "effective_passes")
    private Integer effectivePasses;

    @Column(name = "score")
    private Double score;
}