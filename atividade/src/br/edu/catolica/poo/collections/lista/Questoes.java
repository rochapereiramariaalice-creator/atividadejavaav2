package br.edu.catolica.poo.collections.lista;

import java.util.*;
import java.util.stream.*;

public class Questoes {

    static class Pessoa {
        String nome;
        int idade;

        Pessoa(String nome, int idade) {
            this.nome = nome;
            this.idade = idade;
        }

        @Override
        public String toString() {
            return nome + "(" + idade + ")";
        }
    }

    static class Pedido {
        int id;
        double valor;

        Pedido(int id, double valor) {
            this.id = id;
            this.valor = valor;
        }
    }

    public static void main(String[] args) {

        // 1 -
        List<Integer> lista1 = Arrays.asList(4,25,32,78,45,13,10,77,58,61,52);
        List<Integer> pares = lista1.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("1: " + pares);

        // 2 -
        List<String> nomes = Arrays.asList("ana", "carlos", "maria");
        List<String> maiusculos = nomes.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("2: " + maiusculos);

        // 3 -
        List<Integer> lista3 = Arrays.asList(1,2,3,4);
        System.out.print("3: ");
        lista3.forEach(n -> System.out.print((n * 2) + " "));
        System.out.println();

        // 4 -
        List<Integer> lista4 = Arrays.asList(4,25,32,5,45,13,8,77,58,2,52);
        long count = lista4.stream()
                .filter(n -> n > 10)
                .count();
        System.out.println("4: " + count);

        // 5 -
        List<String> lista5 = Arrays.asList("Pedro", "Ana", "José", "Maria", "Antonia", "Augusto", "Carlos", "Francisco");
        List<String> resultado5 = lista5.stream()
                .filter(n -> n.startsWith("A"))
                .sorted()
                .toList();
        System.out.println("5: " + resultado5);

        // 6 -
        List<Integer> lista6 = Arrays.asList(10, 20, 30, 5);
        int max = lista6.stream()
                .max(Integer::compare)
                .orElseThrow();
        System.out.println("6: " + max);

        // 7 -
        List<Integer> lista7 = Arrays.asList(1,2,3,4,5);
        int soma = lista7.stream()
                .reduce(0, Integer::sum);
        System.out.println("7: " + soma);

        // 8 -
        List<String> palavras = Arrays.asList("banana", "uva", "abacaxi", "kiwi", "morango");
        long count8 = palavras.stream()
                .filter(p -> p.length() > 5)
                .count();
        System.out.println("8: " + count8);

        // 9 -
        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("Ana", 17),
                new Pessoa("Carlos", 20),
                new Pessoa("Maria", 25)
        );

        List<String> nomes9 = pessoas.stream()
                .filter(p -> p.idade > 18)
                .map(p -> p.nome)
                .toList();
        System.out.println("9: " + nomes9);

        // 10 -
        Map<Integer, List<Pessoa>> agrupado = pessoas.stream()
                .collect(Collectors.groupingBy(p -> p.idade));
        System.out.println("10: " + agrupado);

        // 11 -
        List<Integer> lista11 = Arrays.asList(5,3,1,2,3,4,5);
        List<Integer> resultado11 = lista11.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("11: " + resultado11);

        // 12 -
        List<Integer> lista12 = Arrays.asList(1,2,3,4);
        boolean todosPositivos = lista12.stream()
                .allMatch(n -> n > 0);
        System.out.println("12: " + todosPositivos);

        // 13 -
        List<Pedido> pedidos = Arrays.asList(
                new Pedido(1, 100.0),
                new Pedido(2, 200.0),
                new Pedido(3, 50.0)
        );

        double total = pedidos.stream()
                .map(p -> p.valor)
                .reduce(0.0, Double::sum);
        System.out.println("13: " + total);

        // 14 - 
        List<Integer> lista14 = Arrays.asList(10,20,30,40,50);
        int segundoMaior = lista14.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();
        System.out.println("14: " + segundoMaior);

        // 15 -
        List<String> lista15 = Arrays.asList("java", "python", "c", "javascript");
        Map<Integer, List<String>> porTamanho = lista15.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("15: " + porTamanho);

        // 16 -
        Map<Boolean, List<Pessoa>> particionado = pessoas.stream()
                .collect(Collectors.partitioningBy(p -> p.idade >= 18));
        System.out.println("16: " + particionado);
    }
}