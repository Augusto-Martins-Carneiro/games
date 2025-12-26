package com.sinodal.demo.model;

import com.sinodal.demo.enums.PlayerColor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private PlayerColor color;

    @ManyToOne
    @JoinColumn(name = "game_id")
    private Game game;

    public Player(String name, PlayerColor color) {
        this.name = name;
        this.color = color;
    }

}
