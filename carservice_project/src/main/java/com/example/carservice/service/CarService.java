
package com.example.carservice.service;

import com.example.carservice.model.Car;
import java.util.List;

public interface CarService {
    Car save(Car car);
    List<Car> findAll();
    Car update(Long id, Car car);
    void deleteById(Long id);
}
