package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.NonDisclosureAgreementFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NonDisclosureAgreementFormRepository
        extends JpaRepository<NonDisclosureAgreementFormEntity, Long> {

    boolean existsByUserEntity(UserEntity user);

    Optional<NonDisclosureAgreementFormEntity> findByUserEntityId(Long userId);
}

