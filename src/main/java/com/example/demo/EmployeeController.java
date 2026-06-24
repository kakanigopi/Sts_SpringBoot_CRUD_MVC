package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // HOME PAGE

    @GetMapping("/home")
    public String home() {

        return "index";
    }

    // ADD PAGE

    @GetMapping("/add")
    public String addPage() {

        return "addEmployee";
    }

    // SAVE EMPLOYEE

    @PostMapping("/save")
	public String SaveEmployee(@ModelAttribute Employee emp) {
		service.saveEmployee(emp);
		return "DataInsertedSuccess";
	}

    // VIEW PAGE

    
    @GetMapping("/viewPage")
    public String viewPage() {
        return "viewEmployees";
    }
    
    // Read only one Record
    @PostMapping("/viewEmployees")
    public String getEmployeeById(@RequestParam Integer eid, Model model) {

        Employee emp = service.getEmployeeById(eid);

        model.addAttribute("employee", emp);

        return "Employee-result";
    }
    //Read All Records
    
    
    
    @GetMapping("/employees")
    public String getAllEmployees(Model model) {

        List<Employee> empList = service.getAllEmployees();

        model.addAttribute("employees", empList);

        return "Employee-AllResults";
    }
   

    // UPDATE PAGE

    @GetMapping("/updatePage")
    public String updatePage() {

        return "updateEmployee";
    }

    // UPDATE EMPLOYEE

    @PostMapping("/update")
    public String updateEmployee(@ModelAttribute Employee emp, Model model) {

        model.addAttribute("msg",service.updateEmployee(emp));

        return "DataUpdatedSuccess";
    }

    // DELETE PAGE

    @GetMapping("/deletePage")
    public String deletePage() {

        return "deleteEmployee";
    }

    // DELETE EMPLOYEE

    @PostMapping("/delete")
    public String deleteEmployee(@RequestParam Integer id,Model model) {

        model.addAttribute("msg", service.deleteEmployee(id));

        return "DataDeletedSuccess";
    }
}