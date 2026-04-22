package com.session13_btth.repository;

import com.session13_btth.model.Appointment;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppointmentRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Appointment> findPendingAppointments() {
        String hql = "FROM Appointment a WHERE a.status = 0 ORDER BY a.appointmentTime ASC";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Appointment.class)
                .getResultList();
    }

    public void save(Appointment appointment) {
        sessionFactory.getCurrentSession().persist(appointment);
    }

    public Appointment findById(Long id) {
        return sessionFactory.getCurrentSession().get(Appointment.class, id);
    }

    public void update(Appointment appointment) {
        sessionFactory.getCurrentSession().merge(appointment);
    }
}
