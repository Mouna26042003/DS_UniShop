package tn.unishop.unishop_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.unishop_api.entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer> { }