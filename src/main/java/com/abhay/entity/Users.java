package com.abhay.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true)
    private String email;
    private String name ;
    private String password;
    private String image;
    private Boolean Enabled = true;
    private Instant createdAt = Instant.now();
    private Instant updateAt = Instant.now();
    @Enumerated(EnumType.STRING)
    private Provider provider=Provider.LOCAL;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name= "user_roles",joinColumns =@JoinColumn(name = "user_id"),inverseJoinColumns = @JoinColumn(name="role_id"))
    public Set<Role> roles = new HashSet<>();

    @PrePersist
    protected void onCreate(){
        Instant now = Instant.now();
        if (createdAt == null ) createdAt = now;
        updateAt=now;

    }
    @PreUpdate
    protected void onUpdate(){
        updateAt = Instant.now();
    }
}
