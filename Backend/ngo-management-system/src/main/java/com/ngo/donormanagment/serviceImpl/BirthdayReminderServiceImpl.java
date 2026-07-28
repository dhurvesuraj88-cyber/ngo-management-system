package com.ngo.donormanagment.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.donormanagment.dto.BirthdayReminderRequest;
import com.ngo.donormanagment.dto.BirthdayReminderResponse;
import com.ngo.donormanagment.entity.BirthdayReminder;
import com.ngo.donormanagment.entity.IndividualDonor;
import com.ngo.donormanagment.repository.BirthdayReminderRepository;
import com.ngo.donormanagment.repository.IndividualDonorRepository;
import com.ngo.donormanagment.service.BirthdayReminderService;

@Service
public class BirthdayReminderServiceImpl implements BirthdayReminderService {

    private final BirthdayReminderRepository repository;
    private final IndividualDonorRepository donorRepository;

    public BirthdayReminderServiceImpl(
            BirthdayReminderRepository repository,
            IndividualDonorRepository donorRepository) {

        this.repository = repository;
        this.donorRepository = donorRepository;
    }

    @Override
    public BirthdayReminderResponse create(BirthdayReminderRequest request) {

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        BirthdayReminder reminder = new BirthdayReminder();

        reminder.setDonor(donor);
        reminder.setReminderType(request.getReminderType());
        reminder.setReminderDate(request.getReminderDate());
        reminder.setNotificationStatus(request.getNotificationStatus());

        BirthdayReminder saved = repository.save(reminder);

        return mapToResponse(saved);
    }

    @Override
    public List<BirthdayReminder> getAll() {
        return repository.findAll();
    }

    @Override
    public BirthdayReminder getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder Not Found"));
    }

    @Override
    public BirthdayReminderResponse update(Long id, BirthdayReminderRequest request) {

        BirthdayReminder reminder = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder Not Found"));

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        reminder.setDonor(donor);
        reminder.setReminderType(request.getReminderType());
        reminder.setReminderDate(request.getReminderDate());
        reminder.setNotificationStatus(request.getNotificationStatus());

        BirthdayReminder updated = repository.save(reminder);

        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {

        repository.deleteById(id);
    }

    private BirthdayReminderResponse mapToResponse(BirthdayReminder reminder) {

        BirthdayReminderResponse response = new BirthdayReminderResponse();

        response.setReminderId(reminder.getReminderId());

        if (reminder.getDonor() != null) {
            response.setDonorId(reminder.getDonor().getDonorId());
        }

        response.setReminderType(reminder.getReminderType());
        response.setReminderDate(reminder.getReminderDate());
        response.setNotificationStatus(reminder.getNotificationStatus());
        response.setCreatedAt(reminder.getCreatedAt());

        return response;
    }
}