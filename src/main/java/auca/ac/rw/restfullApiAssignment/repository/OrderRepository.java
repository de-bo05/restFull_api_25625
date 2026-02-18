package auca.ac.rw.restfullApiAssignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
