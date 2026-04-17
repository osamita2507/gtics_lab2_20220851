package com.example.lab2_20220851.repository;

import com.example.lab2_20220851.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;


public interface MascotaRepository extends JpaRepository<Mascota, Integer>  {

    @Query(value = "SELECT * FROM clinica_veterinaria.mascota", nativeQuery = true)

    List<Mascota> buscarMascota(String texto);

}
