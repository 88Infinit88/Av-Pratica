package com.example.demo.Repository;

import com.example.demo.Entity.Recursos;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RecursosRepository extends BaseRepository<Recursos, Long> {

    @Query("""
            SELECT COUNT(r) > 0
            FROM Reserva r 
            WHERE r.ambiente.id = :id
            AND r.ativo = true
            """)
    boolean estaEmUso(Long id);
}
