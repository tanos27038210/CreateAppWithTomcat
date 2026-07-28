package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> carList = List.of(
            new Car("Jiguli", 1, 1987),
            new Car("Jiguli", 3, 1988),
            new Car("Jiguli", 2, 1989),
            new Car("Damas", 1, 2002),
            new Car("Matiz", 4, 2009)
    );

    public List<Car> getCarList(Integer count) {
        if (count == null || count >= carList.size()) {
            return carList;
        }
        int limit = (count <= 0) ? 0 : count;

        return carList.stream()
                .limit(limit)
                .toList();
    }

}
