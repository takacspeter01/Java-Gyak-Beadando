package org.example.java_gyak_spring_beadando.repository;

import org.example.java_gyak_spring_beadando.entity.KapcsolatUzenet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KapcsolatUzenetRepository extends JpaRepository<KapcsolatUzenet, Long> {

    List<KapcsolatUzenet> findAllByOrderByKuldveEkkorDescIdDesc();
}
