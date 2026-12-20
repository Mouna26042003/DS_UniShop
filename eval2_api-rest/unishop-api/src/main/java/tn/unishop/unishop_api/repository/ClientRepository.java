package tn.unishop.unishop_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.unishop_api.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> { }