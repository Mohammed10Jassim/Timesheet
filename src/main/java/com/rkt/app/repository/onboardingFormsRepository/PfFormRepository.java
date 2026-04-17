package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.PfFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PfFormRepository extends JpaRepository<PfFormEntity, Long> {

    boolean existsByUserEntity(UserEntity user);

    Optional<PfFormEntity> findByUserEntityId(Long userId);
}
