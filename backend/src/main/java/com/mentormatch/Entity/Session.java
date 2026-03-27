package com.mentormatch.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.boot.availability.AvailabilityState;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación con el Mentor (User con rol MENTOR)
    @ManyToOne
    @JoinColumn(name = "mentor_id", nullable = false)
    private User mentor;

    // Relación con el Estudiante (User con rol STUDENT)
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    // Relación con la disponibilidad específica (deberás crear esta entidad luego)
    @ManyToOne
    @JoinColumn(name = "availability_id", nullable = false)
    private AvailabilityState availability;

    @Column(name = "session_start", nullable = false)
    private LocalDateTime sessionStart;

    @Column(name = "session_end", nullable = false)
    private LocalDateTime sessionEnd;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionStatus status;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Enum para controlar los estados de la sesión
    public enum SessionStatus {
        PENDING, SCHEDULED, COMPLETED, CANCELLED
    }

}
