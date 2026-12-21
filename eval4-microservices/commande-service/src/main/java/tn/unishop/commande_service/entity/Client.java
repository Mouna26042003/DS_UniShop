package tn.unishop.commande_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "client")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String email;

    public Client() { }
    public Client(String nom, String email) { this.nom = nom; this.email = email; }

    public Integer getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
}