
package com.example.carservice.controller;

import com.example.carservice.model.Car;
import com.example.carservice.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("cars", service.findAll());
        model.addAttribute("car", new Car());
        return "index";
    }

    @PostMapping("/save")
    public String save(Car car) {
        service.save(car);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }
}
