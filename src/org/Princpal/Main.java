package org.Princpal;


import org.model.Carro;

public class Main {
    public static void main(String[] args) {

        Carro carro = new Carro("Hyumdai", "130", 2020, 30000.0);

        Carro carro2 = new Carro("Ford", "ford1500", 2021, 100000.0);

        carro.exibirdetalhes();

        carro2.exibirdetalhes();

     }


}