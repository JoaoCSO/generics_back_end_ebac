package br.com.jcsilva;

import java.util.ArrayList;
import java.util.List;

// Classe abstrata
abstract class Carro {
    private String modelo;
    private String marca;

    public Carro(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public abstract void exibirInfo();
}

// Classes concretas
class Honda extends Carro {
    public Honda(String modelo) {
        super("Honda", modelo);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Carro da marca: " + getMarca() + " | Modelo: " + getModelo());
    }
}

class Toyota extends Carro {
    public Toyota(String modelo) {
        super("Toyota", modelo);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Carro da marca: " + getMarca() + " | Modelo: " + getModelo());
    }
}

// Classe principal com uso de Generics
public class Main {
    public static void main(String[] args) {
        // Lista genérica de carros
        List<Carro> listaDeCarros = new ArrayList<>();

        // Adicionando diferentes carros
        listaDeCarros.add(new Honda("Civic"));
        listaDeCarros.add(new Toyota("Corolla"));
        listaDeCarros.add(new Honda("Fit"));

        // Exibindo informações dos carros
        System.out.println("=== Lista de Carros ===");
        for (Carro c : listaDeCarros) {
            c.exibirInfo();
        }
    }
}
