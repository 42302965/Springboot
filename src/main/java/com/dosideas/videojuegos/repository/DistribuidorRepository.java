/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.dosideas.videojuegos.repository;

import com.dosideas.videojuegos.domain.Distribuidor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Ricardo
 */
public interface DistribuidorRepository extends JpaRepository<Distribuidor, Integer> {
    
}