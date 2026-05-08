package uz.app.test.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import uz.app.test.entity.Car;
import uz.app.test.projection.CarProjection;

import java.util.List;

@RepositoryRestResource(path = "car",excerptProjection = CarProjection.class)
public interface CarRepository extends JpaRepository<Car,Long> {

    @RestResource(exported = false)
    Page<Car> findAll(Pageable pageable);
    @RestResource(path = "availableCars")
    List<Car> findAllByOwnerIsNull();
}
