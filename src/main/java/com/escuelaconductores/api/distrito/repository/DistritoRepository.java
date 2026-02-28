package com.escuelaconductores.api.distrito.repository;

import com.escuelaconductores.api.distrito.entity.Distrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DistritoRepository extends JpaRepository<Distrito, Long> {
    @Query("SELECT d FROM Distrito d WHERE d.provincia.id = :provinciaId")
    List<Distrito> findByIdProvincia(Long provinciaId);
}
