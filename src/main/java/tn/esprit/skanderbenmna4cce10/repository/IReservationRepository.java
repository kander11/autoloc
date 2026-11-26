package tn.esprit.skanderbenmna4cce10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.skanderbenmna4cce10.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    
    List<Reservation> findByClientEmail(String email);


}