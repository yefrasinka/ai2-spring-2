package com.example.meteo.repository;

import com.example.meteo.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {
    Page<Location> findByCountryCodeIgnoreCase(String countryCode, Pageable pageable);
    Optional<Location> findByCityIgnoreCase(String city);
}
