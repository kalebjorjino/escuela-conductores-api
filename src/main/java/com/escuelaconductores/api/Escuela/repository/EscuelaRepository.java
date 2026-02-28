package com.escuelaconductores.api.escuela.repository;

import com.escuelaconductores.api.escuela.entity.Escuela;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EscuelaRepository extends JpaRepository<Escuela, Long> {

    @Procedure(procedureName = "sp_insertar_escuela")
    void insertarEscuela(
            @Param("p_ruc") String ruc,
            @Param("p_nombre") String nombre,
            @Param("p_direccion") String direccion,
            @Param("p_id_distrito") Long idDistrito,
            @Param("p_correo") String correo,
            @Param("p_telefono") String telefono,
            @Param("p_estado") String estado
    );

    @Query(value = "CALL sp_buscar_escuela_avanzado(:departamento, :provincia, :distrito, :escuela)", nativeQuery = true)
    List<Escuela> buscarAvanzado(
            @Param("departamento") String departamento,
            @Param("provincia") String provincia,
            @Param("distrito") String distrito,
            @Param("escuela") String escuela
    );

    // Búsqueda Global: Busca el término en RUC, Nombre o Dirección
    @Query("SELECT e FROM Escuela e WHERE " +
           "LOWER(e.nombreEstablecimiento) LIKE LOWER(CONCAT('%', :termino, '%')) OR " +
           "e.ruc LIKE CONCAT('%', :termino, '%') OR " +
           "LOWER(e.direccion) LIKE LOWER(CONCAT('%', :termino, '%'))")
    List<Escuela> buscarGlobal(@Param("termino") String termino);
}
