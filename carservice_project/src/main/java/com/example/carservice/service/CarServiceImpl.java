
package com.example.carservice.service;

import com.example.carservice.model.Car;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CarServiceImpl implements CarService {

    private Map<Long, Car> cars = new HashMap<>();
    private Long counter = 1L;

    @Override
    public Car save(Car car) {
        car.setId(counter++);
        cars.put(car.getId(), car);
        return car;
    }

    @Override
    public List<Car> findAll() {
        return new ArrayList<>(cars.values());
    }

    @Override
    public Car update(Long id, Car car) {
        if(cars.containsKey(id)) {
            car.setId(id);
            cars.put(id, car);
            return car;
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        cars.remove(id);
    }
}
