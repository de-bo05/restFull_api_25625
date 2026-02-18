package auca.ac.rw.restfullApiAssignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
}
