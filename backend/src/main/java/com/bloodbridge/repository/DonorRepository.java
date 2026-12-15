package com.bloodbridge.repository;
import com.bloodbridge.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DonorRepository extends JpaRepository<Donor, Long> {
    List<Donor> findByAvailableTrueAndBloodGroupIgnoreCaseAndCityContainingIgnoreCase(String bloodGroup, String city);
    List<Donor> findByAvailableTrueAndCityContainingIgnoreCase(String city);
    boolean existsByEmailIgnoreCase(String email);
}
