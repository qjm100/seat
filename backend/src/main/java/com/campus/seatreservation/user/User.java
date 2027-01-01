package com.campus.seatreservation.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.hibernate.annotations.UuidGenerator;
import java.util.UUID;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.Instant;
@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_users_student_no", columnNames = "student_no"),
                @UniqueConstraint(name = "uk_user_email", columnNames = "email")
        }
)
public class User {
        @Id
        @UuidGenerator (style = UuidGenerator.Style.VERSION_7)
        private UUID id;

        @Column(name = "student_no", nullable = false, length = 20)
        private String studentNo;

        @Column(nullable = false,length = 50)
        private String name;

        @Column(nullable = false, length = 100)
        private String email;

        @Column(name = "password_hash", nullable = false, length = 100)
        private String passwordHash;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false, length = 10)
        private Role role;

        @Column(nullable = false)
        private boolean enabled;

        @Column(name = "create_at", nullable = false, updatable = false)
        private Instant createAt;

        protected User() {

        }

        public static User createUser(
                String studentNo,
                String name,
                String email,
                String passwordHash
        ) {
                User user = new User();
                user.studentNo = studentNo;
                user.name = name;
                user.email = email;
                user.passwordHash = passwordHash;
                user.role = Role.STUDENT;
                user.enabled = true;
                return user;
        }
        @PrePersist
        void onCreate() {
                this.createAt = Instant.now();
        }

        public UUID getId() {
                return id;
        }

        public String getStudentNo() {
                return studentNo;
        }

        public String getName() {
                return name;
        }

        public String getEmail() {
                return email;
        }

        public Role getRole() {
                return role;
        }

        public String getPasswordHash() {
                return passwordHash;
        }

        public boolean isEnabled() {
                return enabled;
        }

        public Instant getCreateAt() {
                return createAt;
        }
}
