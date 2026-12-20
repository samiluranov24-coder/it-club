package com.example.demo.controller;

import com.example.demo.exception.NotFoundException;
import com.example.demo.exception.ValidationException;
import com.example.demo.model.JoinRequest;
import com.example.demo.service.JoinRequestService;
import com.example.demo.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Customer UI. */
@Controller
public class PublicController {
    private final ProjectService projects;
    private final JoinRequestService requests;

    public PublicController(ProjectService projects, JoinRequestService requests) {
        this.projects = projects;
        this.requests = requests;
    }

    @GetMapping("/")
    public String index() { return "index"; }

    @GetMapping("/projects")
    public String projects(Model model) {
        model.addAttribute("projects", projects.getAll());
        return "projects";
    }

    @GetMapping("/projects/{id}")
    public String project(@PathVariable int id, Model model) {
        model.addAttribute("project", projects.getById(id));
        return "project";
    }

    @PostMapping("/projects/{id}/join")
    public String join(@PathVariable int id, @RequestParam String code, RedirectAttributes ra) {
        try {
            projects.join(id, code.trim());
            ra.addFlashAttribute("message", "You joined the project!");
        } catch (ValidationException | NotFoundException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/projects/" + id;
    }

    @GetMapping("/apply")
    public String applyForm(Model model) {
        model.addAttribute("joinRequest", new JoinRequest());
        return "apply";
    }

    @PostMapping("/apply")
    public String apply(@Valid @ModelAttribute("joinRequest") JoinRequest r, BindingResult br,
                        RedirectAttributes ra) {
        if (br.hasErrors()) return "apply";
        requests.submit(r);
        ra.addFlashAttribute("message", "Application sent! Wait for admin approval.");
        return "redirect:/apply";
    }
}
