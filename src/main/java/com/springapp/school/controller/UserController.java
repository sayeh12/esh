package com.springapp.school.controller;

import com.springapp.school.dto.UserDTO;
import com.springapp.school.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.findAllUsers());
        return "users";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("userDTO", new UserDTO());
        return "add-user";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute UserDTO userDTO, BindingResult result) {
        if (result.hasErrors()) {
            return "add-user";
        }
        userService.addUser(userDTO);
        return "redirect:/users";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("userDTO", userService.findUserById(id));
        return "edit-user";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute UserDTO userDTO, BindingResult result) {
        if (result.hasErrors()) {
            return "edit-user";
        }
        userService.updateUser(id, userDTO);
        return "redirect:/users";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
