package tn.unishop.commande_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.commande_service.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> { }