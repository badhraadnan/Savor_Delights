package com.resturent.savorDelights.entity;

import com.resturent.savorDelights.Enum.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Items {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long itemId;

        private String name;

        private String description;

        private Double price;

        private String imageUrl;



        @Enumerated(EnumType.STRING)
        private Status status;

        private LocalDateTime createdAt;

        private LocalDateTime updatedAt;


        @ManyToOne
        @JoinColumn(name = "catId")
        private Category category;

        @PrePersist
        public void setValue(){
            this.createdAt = LocalDateTime.now();
            this.updatedAt = LocalDateTime.now();
        }



}
