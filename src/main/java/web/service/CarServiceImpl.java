package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> carList;

    public CarServiceImpl() {
        carList = new ArrayList<>();
        carList.add(new Car("BMW", "X5", 2020));
        carList.add(new Car("Audi", "A6", 2021));
        carList.add(new Car("Tesla", "Model 3", 2022));
        carList.add(new Car("Lada", "Vesta", 2023));
        carList.add(new Car("Ford", "Focus", 2019));
    }

    @Override
    public List<Car> getCars(Integer count) {
        if (count == null || count >= 5) {
            return carList;
        }

        return carList.stream().limit(count).collect(Collectors.toList());
    }
}
