package com.example.demo.controller;

import com.example.demo.model.Drones;
import com.example.demo.service.DroneService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/drones")
public class DroneWebController {
    private final DroneService service;

    public DroneWebController(DroneService service) {
        this.service = service;
    }

    @GetMapping
    public String showList(Model model) { //джава в штмл
        model.addAttribute("drones", service.show());
        return "drones";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("drone", new Drones());
        return "add-drone";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("drone") Drones drone) {
        service.add(drone);
        return "redirect:/ui/drones";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Drones drone = service.find(id);
        if (drone == null) {
            return "redirect:/ui/drones";
        }
        model.addAttribute("drone", drone);
        return "edit-drone";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable("id") int id, @ModelAttribute("drone") Drones drone) {
        service.update(id, drone);
        return "redirect:/ui/drones";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        service.delete(id);
        return "redirect:/ui/drones";
    }
}
