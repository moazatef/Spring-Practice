package com.moza.demomoza;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;




@Controller
public class StaffController {

  List<Staff> AllStaff = new  ArrayList<>();

    @GetMapping("/")
    public String staffDetials(Model model) {
      model.addAttribute("addNewStaff", new Staff());
      return "addNewStaff";
    }

    @PostMapping("/datasubmation")
    public String datasubmitForm(Staff staff) {
      AllStaff.add(staff);
      return "redirect:/getAllStaff";
    }
    

    @GetMapping("/getAllStaff")
    public String getallStaff(Model model) {
      model.addAttribute("AllStaff", AllStaff);
        return "getAllStaff";
    }
    
    

    
}