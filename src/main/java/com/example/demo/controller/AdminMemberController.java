package com.example.demo.controller;

import com.example.demo.dto.MemberForm;
import com.example.demo.exception.ValidationException;
import com.example.demo.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/admin/members")
public class AdminMemberController {
    private final MemberService service;

    public AdminMemberController(MemberService service) { this.service = service; }

    @GetMapping
    public String list(@RequestParam(required = false) String department,
                       @RequestParam(required = false) String sort, Model model) {
        model.addAttribute("members", service.getAll(department, sort));
        model.addAttribute("stats", service.getStatistics());
        return "admin/members";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        MemberForm f = new MemberForm();
        f.setJoinDate(LocalDate.now());
        f.setMembershipFee(BigDecimal.ZERO);
        f.setDirection("Programming");
        return form(model, f, "/admin/members", "Add member");
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") MemberForm f, BindingResult br,
                         Model model, RedirectAttributes ra) {
        if (!br.hasErrors()) {
            try {
                service.create(f);
                ra.addFlashAttribute("message", "Member added");
                return "redirect:/admin/members";
            } catch (ValidationException e) {
                br.reject("business", e.getMessage());
            }
        }
        return form(model, null, "/admin/members", "Add member");
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        return form(model, service.getForm(id), "/admin/members/" + id, "Edit member");
    }

    @PostMapping("/{id}")
    public String update(@PathVariable int id, @Valid @ModelAttribute("form") MemberForm f,
                         BindingResult br, Model model, RedirectAttributes ra) {
        if (!br.hasErrors()) {
            try {
                service.update(id, f);
                ra.addFlashAttribute("message", "Member updated");
                return "redirect:/admin/members";
            } catch (ValidationException e) {
                br.reject("business", e.getMessage());
            }
        }
        return form(model, null, "/admin/members/" + id, "Edit member");
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("message", "Member deleted");
        return "redirect:/admin/members";
    }

    private String form(Model model, MemberForm f, String action, String title) {
        if (f != null) model.addAttribute("form", f);
        model.addAttribute("groups", service.getGroups());
        model.addAttribute("action", action);
        model.addAttribute("title", title);
        return "admin/member-form";
    }
}
