package com.escuelaconductores.api.provincia.repository;

import com.escuelaconductores.api.provincia.entity.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProvinciaRepository extends JpaRepository<Provincia, Long> {
    List<Provincia> findByDepartamentoId(Long departamentoId);
}
