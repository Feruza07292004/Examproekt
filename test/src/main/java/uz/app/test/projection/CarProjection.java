package uz.app.test.projection;

import org.springframework.data.rest.core.config.Projection;
import uz.app.test.entity.Car;
import uz.app.test.entity.User;

@Projection(types = Car.class)
public interface CarProjection {
    Long getId();
    String getModel();
    String getBrand();
    User getOwner();


}
