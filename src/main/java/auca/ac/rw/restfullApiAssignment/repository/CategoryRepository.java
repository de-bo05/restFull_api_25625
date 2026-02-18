package auca.ac.rw.restfullApiAssignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
