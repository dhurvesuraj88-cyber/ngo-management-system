package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.dto.ComplianceReminderMasterDto;
import com.ngo.compliance.entity.ComplianceMaster;
import com.ngo.compliance.entity.ComplianceReminderMaster;
import com.ngo.compliance.entity.enums.ReminderStatus;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.compliance.repository.ComplianceMasterRepository;
import com.ngo.compliance.repository.ComplianceReminderMasterRepository;
import com.ngo.compliance.service.ComplianceReminderMasterService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceReminderMasterServiceImpl implements ComplianceReminderMasterService {

    private final ComplianceReminderMasterRepository repository;
    private final ComplianceMasterRepository complianceMasterRepository;

    @Override
    public ComplianceReminderMasterDto create(ComplianceReminderMasterDto dto) {
        ComplianceMaster compliance = complianceMasterRepository.findById(dto.getComplianceId())
                .orElseThrow(() -> ResourceNotFoundException.of("Compliance", dto.getComplianceId()));

        LocalDate reminderDate = dto.getReminderDate();
        if (reminderDate == null && compliance.getExpiryDate() != null) {
            reminderDate = compliance.getExpiryDate().minusDays(dto.getReminderDays());
        }

        ComplianceReminderMaster entity = ComplianceReminderMaster.builder()
                .compliance(compliance)
                .reminderDays(dto.getReminderDays())
                .reminderDate(reminderDate)
                .notificationType(dto.getNotificationType() != null ? dto.getNotificationType() : "SYSTEM")
                .reminderStatus(ReminderStatus.PENDING)
                .sentTo(dto.getSentTo())
                .build();

        return toDto(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceReminderMasterDto> getByCompliance(Long complianceId) {
        return repository.findByCompliance_ComplianceId(complianceId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceReminderMasterDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public int processDueReminders() {
        List<ComplianceReminderMaster> due =
                repository.findByReminderDateLessThanEqualAndReminderStatus(LocalDate.now(), ReminderStatus.PENDING);
        for (ComplianceReminderMaster r : due) {
            // Notification dispatch (email/SMS/system) would be integrated here.
            r.setReminderStatus(ReminderStatus.SENT);
            repository.save(r);
        }
        return due.size();
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException.of("ComplianceReminder", id);
        }
        repository.deleteById(id);
    }

    private ComplianceReminderMasterDto toDto(ComplianceReminderMaster e) {
        return ComplianceReminderMasterDto.builder()
                .reminderId(e.getReminderId())
                .complianceId(e.getCompliance().getComplianceId())
                .reminderDays(e.getReminderDays())
                .reminderDate(e.getReminderDate())
                .notificationType(e.getNotificationType())
                .reminderStatus(e.getReminderStatus())
                .sentTo(e.getSentTo())
                .createdDate(e.getCreatedDate())
                .build();
    }
}
