package org.example.pokemonweb.model;

import jakarta.persistence.*;

@Entity
@Table (name = "DBUser")
public class User {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;
}
