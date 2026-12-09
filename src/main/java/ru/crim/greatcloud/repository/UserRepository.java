package ru.crim.greatcloud.repository;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.repository.CrudRepository;
import ru.crim.greatcloud.entity.UserEntity;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends CrudRepository<UserEntity, UUID> {

    Optional<UserEntity> findByLogin(@Size(max = 32) @NotNull String login);

    void removeUserEntityById(UUID id);
}

