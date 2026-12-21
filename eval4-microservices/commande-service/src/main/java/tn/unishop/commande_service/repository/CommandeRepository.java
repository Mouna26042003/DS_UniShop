package tn.unishop.commande_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.commande_service.entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer> { }