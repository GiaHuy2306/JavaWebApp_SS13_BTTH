package com.session13_btth.service;

import com.session13_btth.model.Appointment;
import com.session13_btth.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    public List<Appointment> getPendingAppointments() {
        return repository.findPendingAppointments();
    }

    public void createAppointment(Appointment appointment) {
        appointment.setStatus(0);
        repository.save(appointment);
    }

    public void callPatient(Long id) {
        Appointment appointment = repository.findById(id);
        if (appointment != null) {
            appointment.setStatus(1);
            repository.update(appointment);
        }
    }
}
