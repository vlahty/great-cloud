package ru.crim.greatcloud.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.util.UUID;

@Data
@Entity
@Table(name = "t_users", schema = "great_cloud")
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    public UserEntity(String login, String password) {
        this.id = UUID.randomUUID();
        this.login = login;
        this.password = password;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "id", nullable = false)
    private UUID id;

    @NotNull
    @Column(name = "c_login", nullable = false)
    private String login;

    @NotNull
    @Column(name = "c_password", nullable = false)
    private String password;

}