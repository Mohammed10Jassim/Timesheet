package com.rkt.app.repository.onboardingFormsRepository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.PaymentGratuityFormEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentGratuityFormRepository extends JpaRepository<PaymentGratuityFormEntity,Long> {

    boolean existsByUserEntity(UserEntity user);

    Optional<PaymentGratuityFormEntity> findByUserEntityId(Long userId);
}
