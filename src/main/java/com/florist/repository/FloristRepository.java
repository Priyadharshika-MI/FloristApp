package com.florist.repository;

import com.florist.entity.Florist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FloristRepository extends JpaRepository<Florist, Long> {
    Optional<Florist> findByPhoneNumber(String phoneNumber);
    boolean existsByPhoneNumber(String phoneNumber);
}
