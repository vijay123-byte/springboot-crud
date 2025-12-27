package com.example.demo.Controller;


import com.example.demo.Model.Employee;
import com.example.demo.Service.Employee_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Employee_Controller {

    @Autowired
    Employee_Service employeeService;

    @GetMapping("/view")
    public  String viewHomepage(Model model)
    {
        model.addAttribute("listemp",employeeService.getAllEmployees());
        System.out.println(employeeService.getAllEmployees());
        return "index";
    }

    @GetMapping("/showNewEmployee")
    public  String showNewEmployee(Model model)
    {
        Employee employee=new Employee();
        model.addAttribute("employee",employee);
        return "new_form";

    }


    @PostMapping("/SaveForm")
    public String SaveEmployee(@ModelAttribute("employee") Employee employee){
           employeeService.SaveEmployee(employee);
           return "redirect:/view";
    }
    @GetMapping("/employee_update/{id}")
    public String showformUpdate(@PathVariable (value="id") long iid , Model model)
    {
        Employee employee=employeeService.getEmployeeById(iid);
        model.addAttribute("employee",employee);
        return "update-form";
    }
    @GetMapping("employee_delete/{id}")
    public String employee_delete_con(@PathVariable(value = "id") long iid)
    {
        employeeService.deleteEmployeeById(iid);
        return "redirect:/view";
    }

}
