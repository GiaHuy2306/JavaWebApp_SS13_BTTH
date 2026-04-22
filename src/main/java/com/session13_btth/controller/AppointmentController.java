package com.session13_btth.controller;


import com.session13_btth.model.Appointment;
import com.session13_btth.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getPendingAppointments());
        return "appointment/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "appointment/add";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("appointment") Appointment appointment, BindingResult result) {
        if (result.hasErrors()) {
            return "appointment/add";
        }
        service.createAppointment(appointment);
        return "redirect:/appointments";
    }

    @GetMapping("/call/{id}")
    public String callPatient(@PathVariable("id") Long id) {
        service.callPatient(id);
        return "redirect:/appointments";
    }
}
