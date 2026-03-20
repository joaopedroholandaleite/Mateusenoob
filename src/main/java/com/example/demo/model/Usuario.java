package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_usuario")
public class Usuario {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private String nome;
        private int idade;
        public Usuario() {}
        public Usuario(String nome, int idade) {
            this.nome = nome;
            this.idade = idade;
        }

    public int getId() {
        return id;
    }

    public int id;

        public String getNome() {
            return nome;
        }
        public int getIdade() {
            return idade;
        }
        public void setNome(String nome) {
            this.nome = nome;
        }
        public void setIdade(int idade) {
            this.idade = idade;
        }
    }
