package com.example.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;

@Controller
public class EmployeeController {

    @Autowired
    EmployeeRepository repo;

    @GetMapping("/")
    public String home(Model model){

        model.addAttribute(
                "employees",
                repo.findAll());

        return "index";
    }

    @GetMapping("/add")
    public String addPage(){

        return "addEmployee";
    }

    @PostMapping("/save")
    public String save(Employee employee){

        repo.save(employee);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model){

        model.addAttribute(
                "employee",
                repo.findById(id).orElse(null));

        return "editEmployee";
    }

    @PostMapping("/update")
    public String update(Employee employee){

        repo.save(employee);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id){

        repo.deleteById(id);

        return "redirect:/";
    }
}