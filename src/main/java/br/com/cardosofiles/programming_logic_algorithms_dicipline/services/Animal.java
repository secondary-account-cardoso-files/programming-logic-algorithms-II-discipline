package br.com.cardosofiles.programming_logic_algorithms_dicipline.services;

public class Animal {
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private Pessoa dono;

    public Animal(String nome, String especie, String raca, int idade, Pessoa dono) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.dono = dono;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

    public Pessoa getDono() {
        return dono;
    }
}
