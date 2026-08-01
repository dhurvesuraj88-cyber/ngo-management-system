package com.ngo.event.repository;

import com.ngo.event.entity.EventRegistration;
import com.ngo.event.entity.enums.RegistrationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {

    Optional<EventRegistration> findByIdAndDeletedFalse(Long id);

    Optional<EventRegistration> findByEventIdAndIdAndDeletedFalse(Long eventId, Long registrationId);

    List<EventRegistration> findByEventIdAndDeletedFalse(Long eventId);

    Page<EventRegistration> findByEventIdAndDeletedFalse(Long eventId, Pageable pageable);

    Page<EventRegistration> findByEventIdAndRegistrationStatusAndDeletedFalse(
            Long eventId, RegistrationStatus registrationStatus, Pageable pageable);

    boolean existsByEventIdAndEmailAndDeletedFalse(Long eventId, String email);

    long countByEventIdAndDeletedFalse(Long eventId);

    long countByDeletedFalse();
}
