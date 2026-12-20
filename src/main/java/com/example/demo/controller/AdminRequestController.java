package com.example.demo.controller;

import com.example.demo.exception.ValidationException;
import com.example.demo.service.JoinRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/requests")
public class AdminRequestController {
    private final JoinRequestService service;

    public AdminRequestController(JoinRequestService service) { this.service = service; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("requests", service.getAll());
        return "admin/requests";
    }

    @PostMapping("/process")
    public String process(@RequestParam int count, RedirectAttributes ra) {
        try {
            ra.addFlashAttribute("message", "Processed: " + service.processNext(count));
        } catch (ValidationException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/requests";
    }

    @PostMapping("/{id}/accept")
    public String accept(@PathVariable int id, RedirectAttributes ra) {
        try {
            service.accept(id);
            ra.addFlashAttribute("message", "Accepted");
        } catch (ValidationException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/requests";
    }

    @PostMapping("/{id}/reject")
    public String reject(@PathVariable int id, RedirectAttributes ra) {
        try {
            service.reject(id);
            ra.addFlashAttribute("message", "Rejected");
        } catch (ValidationException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/requests";
    }
}
