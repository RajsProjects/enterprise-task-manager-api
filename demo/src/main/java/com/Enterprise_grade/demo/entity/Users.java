package com.Enterprise_grade.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "users")
public class Users {

        @Id
        private String id;

        @Indexed(unique = true)
        private String username;

        @Indexed(unique = true)
        private String email;

        private String password;

        private LocalDateTime createdAt;

        private boolean active;

    // getters & setters
    }


