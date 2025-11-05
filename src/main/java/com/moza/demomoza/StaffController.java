package com.moza.demomoza;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class StaffController {

  List<Staff> allStaff = Arrays.asList(
    new Staff("Moaz Atef", "Java Engineer", 30000),
    new Staff("Mahmoud Salah", "Mobile Engineer", 40000),
    new Staff("Ahmed Atef", "Busines Analyst", 80000)  
    );
  

    @GetMapping("/staffdetails")
    public String staffDetials(Model model) {
      model.addAttribute("allstaff", allStaff);

      return "staffdetails";
    }
    
}
