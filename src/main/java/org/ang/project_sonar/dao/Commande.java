package org.ang.project_sonar.dao;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "commandes")
@NoArgsConstructor

@Data
public class Commande {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Commande number is required")
        @Size(max = 50, message = "Commande number must be at most 50 characters")
        private String commandeNumber;

        @Size(max = 255, message = "Description must be at most 255 characters")
        private String description;


        private LocalDateTime creationDate;


        @DecimalMin(value = "0.0", message = "Total amount must be non-negative")
        private BigDecimal totalAmount;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "client_id")
        private User client;

        // Constructors
        public Commande(String commandeNumber, String description, LocalDateTime creationDate, BigDecimal totalAmount) {
                this.commandeNumber = commandeNumber;
                this.description = description;
                this.creationDate = creationDate;
                this.totalAmount = totalAmount;
        }

        // Getters and Setters

        public User getClient() {
            return client;
        }

        public void setClient(User client) {
            this.client = client;
        }
    }




