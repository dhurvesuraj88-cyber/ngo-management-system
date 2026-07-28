package com.ngo.event.repository;

import com.ngo.event.entity.EventInvitation;
import com.ngo.event.entity.enums.InvitationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventInvitationRepository extends JpaRepository<EventInvitation, Long> {

    Optional<EventInvitation> findByIdAndDeletedFalse(Long id);

    Optional<EventInvitation> findByEventIdAndIdAndDeletedFalse(Long eventId, Long invitationId);

    List<EventInvitation> findByEventIdAndDeletedFalse(Long eventId);

    Page<EventInvitation> findByEventIdAndDeletedFalse(Long eventId, Pageable pageable);

    Page<EventInvitation> findByEventIdAndInvitationStatusAndDeletedFalse(
            Long eventId, InvitationStatus invitationStatus, Pageable pageable);

    boolean existsByEventIdAndParticipantEmailAndDeletedFalse(Long eventId, String participantEmail);

    long countByEventIdAndDeletedFalse(Long eventId);

    long countByEventIdAndInvitationStatusAndDeletedFalse(Long eventId, InvitationStatus invitationStatus);

    long countByDeletedFalse();

    long countByInvitationStatusAndDeletedFalse(InvitationStatus invitationStatus);
}
