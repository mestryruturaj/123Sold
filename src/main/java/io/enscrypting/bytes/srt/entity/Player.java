package io.enscrypting.bytes.srt.entity;

import io.enscrypting.bytes.srt.enums.PlayerStrength;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "players")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String firstName;
    private String lastName;
    private int age;
    private PlayerStrength playerStrength;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
}
