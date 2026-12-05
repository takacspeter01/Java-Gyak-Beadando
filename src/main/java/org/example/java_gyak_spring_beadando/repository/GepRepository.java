package org.example.java_gyak_spring_beadando.repository;

import org.example.java_gyak_spring_beadando.entity.Gep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface GepRepository extends JpaRepository<Gep, Long> {

    @Query("SELECT g.gyarto, SUM(g.db) FROM Gep g GROUP BY g.gyarto ORDER BY g.gyarto")
    List<Object[]> getGyartonkentiDarabszam();

}
