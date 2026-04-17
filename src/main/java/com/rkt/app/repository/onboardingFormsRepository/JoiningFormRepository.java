package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.JoiningFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JoiningFormRepository extends JpaRepository<JoiningFormEntity, Long> {
    // keep the relationship-based derived query only
    boolean existsByUserEntity(UserEntity user);

    Optional<JoiningFormEntity> findByUserEntityId(Long userId);
}