package Nocturne.Gym.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id; 

    @Column(name = "email", unique =  true, nullable = false, length = 100)
    private String email; 

    @Column(name = "password", nullable = false, length = 150)
    private String password; 

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private Role role; 

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt; 

    @PrePersist
    public void onRun(){ 
    if(createdAt == null){ 
        createdAt = LocalDateTime.now(); 
    }
    }

    
}
