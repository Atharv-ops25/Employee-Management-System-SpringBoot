package com.app.ems.controller;

import com.app.ems.model.Employee;
import com.app.ems.model.User;
import com.app.ems.service.EmployeeService;
import com.app.ems.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // 1. NEW: Autowire the UserService to find user details
    @Autowired
    private UserService userService;

    // 2. NEW: Helper method to add the user's full name to the model
    private void addWelcomeMessage(Model model, Principal principal) {
        if (principal != null) {
            // principal.getName() returns the email (username)
            User user = userService.findByEmail(principal.getName());
            model.addAttribute("userFullname", user.getFirstName() + " " + user.getLastName());
        } else {
            model.addAttribute("userFullname", "Guest");
        }
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/showNewEmployeeForm")
    public String showNewEmployeeForm(Model model, Principal principal) {
        // We add the welcome message here too so the navbar looks good
        addWelcomeMessage(model, principal); 
        
        Employee employee = new Employee();
        model.addAttribute("employee", employee);
        return "new_employee";
    }

    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {
        System.out.println("Saving Employee: " + employee.getFirstName() + " " + employee.getLastName());
        employeeService.saveEmployee(employee);
        return "redirect:/";
    }

    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model, Principal principal) {
        addWelcomeMessage(model, principal); // Add Name
        
        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        return "update_employee.html";
    }

    @GetMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable(value = "id") long id) {
        this.employeeService.deleteEmployeeById(id);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String searchEmployees(@RequestParam("firstName") String firstName, Model model, Principal principal) {
        addWelcomeMessage(model, principal); // Add Name so it doesn't disappear on search
        
        List<Employee> list = employeeService.searchByFirstName(firstName);
        model.addAttribute("listEmployees", list);
        return "index";
    }

    // 1. THE HOME PAGE
    // Update: Add 'Principal principal' to arguments
    @GetMapping("/")
    public String viewHomePage(Model model, Principal principal) {
        // Pass principal to the next method
        return findPaginated(1, "firstName", "asc", model, principal);
    }

    // 2. THE PAGINATION & SORTING METHOD
    // Update: Add 'Principal principal' to arguments
    @GetMapping("/page/{pageNo}")
    public String findPaginated(@PathVariable(value = "pageNo") int pageNo,
            @RequestParam("sortField") String sortField,
            @RequestParam("sortDir") String sortDir,
            Model model,
            Principal principal) { // <--- Added here

        int pageSize = 5;
        Page<Employee> page = employeeService.findPaginated(pageNo, pageSize, sortField, sortDir);
        List<Employee> listEmployees = page.getContent();

        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());

        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        model.addAttribute("listEmployees", listEmployees);

        // 3. NEW: Call the helper method to put the name on the screen
        addWelcomeMessage(model, principal);

        return "index";
    }
}