package uz.app.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import uz.app.test.entity.User;

@RepositoryRestResource
public interface UserRepository extends JpaRepository<User, Integer> {
}
