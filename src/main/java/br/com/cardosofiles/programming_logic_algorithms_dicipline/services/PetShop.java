package br.com.cardosofiles.programming_logic_algorithms_dicipline.services;

import java.util.ArrayList;
import java.util.List;

public class PetShop {
    private String nome;
    private List<Pessoa> clientes;

    public PetShop(String nome) {
        this.nome = nome;
        this.clientes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<Pessoa> getClientes() {
        return clientes;
    }

    public void adicionarCliente(Pessoa pessoa) {
        clientes.add(pessoa);
    }

    public void removerCliente(Pessoa pessoa) {
        clientes.remove(pessoa);
    }

    public void listarAnimais() {
        for (Pessoa cliente : clientes) {
            for (Animal animal : cliente.getAnimais()) {
                System.out.println("Animal: " + animal.getNome() + ", Espécie: "
                        + animal.getEspecie() + ", Dono: " + cliente.getNome());
            }
        }
    }

    public void realizarBanho(Animal animal) {
        System.out.println("Banho realizado para " + animal.getNome());
    }

    public void realizarTosa(Animal animal) {
        System.out.println("Tosa realizada para " + animal.getNome());
    }

    public void realizarConsultaVeterinaria(Animal animal) {
        System.out.println("Consulta veterinária realizada para " + animal.getNome());
    }
}
