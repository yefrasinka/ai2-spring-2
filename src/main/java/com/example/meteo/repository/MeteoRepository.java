package com.example.meteo.repository;

import com.example.meteo.domain.Meteo;
import com.example.meteo.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.time.LocalDate;

@RepositoryRestResource(path = "meteos")
public interface MeteoRepository extends JpaRepository<Meteo, Long> {
    Page<Meteo> findByLocation(Location location, Pageable pageable);
    Page<Meteo> findByDateGreaterThanEqualAndLocation(LocalDate date, Location location, Pageable pageable);
}
