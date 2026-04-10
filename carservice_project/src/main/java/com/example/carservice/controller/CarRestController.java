
package com.example.carservice.controller;

import com.example.carservice.model.Car;
import com.example.carservice.service.CarService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarRestController {

    private final CarService service;

    public CarRestController(CarService service) {
        this.service = service;
    }

    @PostMapping
    public Car save(@RequestBody Car car) {
        return service.save(car);
    }

    @GetMapping
    public List<Car> findAll() {
        return service.findAll();
    }

    @PutMapping("/{id}")
    public Car update(@PathVariable Long id, @RequestBody Car car) {
        return service.update(id, car);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}
