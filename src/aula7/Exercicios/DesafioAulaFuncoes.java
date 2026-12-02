package aula7.Exercicios;

import java.util.Scanner;

public class DesafioAulaFuncoes {
    static String[][] usuarios = new String[10][2];
    static int total = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("---- MENU ----");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Consultar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("5 - Sair");
            System.out.println("Digite uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                cadastrar();
            } else if (opcao == 2) {
                consultar();
            } else if (opcao == 3) {
                atualizar();
            } else if (opcao == 4) {
                deletar();
            }
        }
    }

    public static void cadastrar() {
        System.out.println("Digite o nome: ");
        usuarios[total][0] = sc.nextLine();

        System.out.println("Digite o E-mail: ");
        usuarios[total][1] = sc.nextLine();

        total++;
        System.out.println("Cadastrado!");
    }
    public static void consultar() {
        System.out.println("\nID | Nome | E-mail");
        for (int i = 0; i < total; i++) {
            System.out.println(i + " | " + usuarios[i][0] + " | " + usuarios[i][1]);

        }
    }
    public static void atualizar() {
        consultar();
        System.out.println("Digite o ID para atualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o Nome para atualizar: ");
        usuarios[id][0] = sc.nextLine();

        System.out.println("Digite o E-mail para atualizar: ");
        usuarios[id][1] = sc.nextLine();

        System.out.println("Atualizado!");

    }
    public static void deletar() {
        consultar();
        System.out.println("Digite o ID para deletar: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = id; i < total; i++) {
            usuarios[i][0] = usuarios[i + 1][0];
            usuarios[i][1] = usuarios[i + 1][1];
        }
        total--;
        System.out.println("Deletado!");
    }
}

