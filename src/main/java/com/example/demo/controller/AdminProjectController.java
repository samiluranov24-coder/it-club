package com.example.demo.controller;

import com.example.demo.dto.ProjectForm;
import com.example.demo.exception.ValidationException;
import com.example.demo.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/projects")
public class AdminProjectController {
    private final ProjectService service;

    public AdminProjectController(ProjectService service) { this.service = service; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("projects", service.getAll());
        return "admin/projects";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        ProjectForm f = new ProjectForm();
        f.setDeadline(LocalDate.now().plusMonths(3));
        return form(model, f, "/admin/projects", "Add project");
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") ProjectForm f, BindingResult br,
                         Model model, RedirectAttributes ra) {
        if (!br.hasErrors()) {
            try {
                service.create(f);
                ra.addFlashAttribute("message", "Project added");
                return "redirect:/admin/projects";
            } catch (ValidationException e) {
                br.reject("business", e.getMessage());
            }
        }
        return form(model, null, "/admin/projects", "Add project");
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        return form(model, service.getForm(id), "/admin/projects/" + id, "Edit project");
    }

    @PostMapping("/{id}")
    public String update(@PathVariable int id, @Valid @ModelAttribute("form") ProjectForm f,
                         BindingResult br, Model model, RedirectAttributes ra) {
        if (!br.hasErrors()) {
            try {
                service.update(id, f);
                ra.addFlashAttribute("message", "Project updated");
                return "redirect:/admin/projects";
            } catch (ValidationException e) {
                br.reject("business", e.getMessage());
            }
        }
        return form(model, null, "/admin/projects/" + id, "Edit project");
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("message", "Project deleted");
        return "redirect:/admin/projects";
    }

    private String form(Model model, ProjectForm f, String action, String title) {
        if (f != null) model.addAttribute("form", f);
        model.addAttribute("action", action);
        model.addAttribute("title", title);
        return "admin/project-form";
    }
}
