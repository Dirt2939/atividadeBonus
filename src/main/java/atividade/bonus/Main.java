package atividade.bonus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

//TODO: arrumar maior e menor

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Numero> nums = new ArrayList<>();
    static ArrayList<Numero> numsBack = new ArrayList<>();
    static int contadorBack = 0;

    static void main() {
        // VALORES PADRÃO, CASO DESEJADO APENAS COMENTE
        Collections.addAll(nums,
                new Numero(3),
                new Numero(4),
                new Numero(1),
                new Numero(10),
                new Numero(7)
        );

        do {
            try {
                System.out.println("\n========== <Menu> ==========");
                System.out.println("""
                         [1] - Adicionar Número
                         [2] - Listar Números
                         [3] - Listar Pares
                         [4] - Listar Impares
                         [5] - Atualizar Número
                         [6] - Deletar Número
                         [7] - Buscar Número
                         [8] - Exibir Média dos Números
                         [9] - Exibir Número Máximo e Mínimo
                         [10] - Ordenar Lista
                        
                         [0] - Sair
                        """);
                int resp = sc.nextInt();
                sc.nextLine(); // Limpar Buffer

                switch (resp) {
                    case 1 -> addNum();
                    case 2 -> showNums();
                    case 3 -> showPairNums();
                    case 4 -> showOddNums();
                    case 5 -> updateNum();
                    case 6 -> removeNum();
                    case 7 -> searchNum();
                    case 8 -> showAverage();
                    case 9 -> showHighestLowestNum();
                    case 10 -> sortList();
                    case 0 -> {
                        return;
                    }
                    default -> throw new RuntimeException("Input inválido");
                }
            } catch (Exception e) {
                System.err.println("\n" + e.getMessage());
            }
        } while (true);
    }

    public static void isNumsEmpty() {
        if (nums.isEmpty()) {
            throw new RuntimeException("Lista vazia!");
        }
    }

    public static void addNum() {
        System.out.println("========== Adicionar ==========");
        System.out.println("Digite o número: ");
        int num = sc.nextInt();
        sc.nextLine(); // Limpar Buffer

        nums.add(new Numero(num));
    }

    public static void showNums() {
        isNumsEmpty();

        System.out.println("========== Listar ==========");
        for (Numero n : nums) {
            System.out.println(n);
        }
    }

    public static void showPairNums() {
        isNumsEmpty();
        boolean found = false;

        System.out.println("========== Listar Pares ==========");
        for (Numero n : nums) {
            if (n.getNum() % 2 == 0) {
                System.out.println(n);
                found = true;
            }
        }

        if (!found) {
            throw new RuntimeException("nenhum número par");
        }
    }

    public static void showOddNums() {
        isNumsEmpty();
        boolean found = false;

        System.out.println("========== Listar Ímpares ==========");
        for (Numero n : nums) {
            if (n.getNum() % 2 != 0) {
                System.out.println(n);
                found = true;
            }
        }

        if (!found) {
            throw new RuntimeException("Não foi encontrado nenhum número ímpar");
        }
    }

    public static int getIndex() {
        isNumsEmpty();

        System.out.println("========== Pesquisar ==========");
        System.out.println("Digite o número: ");
        int num = sc.nextInt();
        sc.nextLine(); // Limpar Buffer

        int index = -1;

        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i).getNum() == num) {
                index = i;
            }
        }

        if (index != -1) { // Verifica se encontrou
            return index;
        } else if (index == -1) {
            throw new RuntimeException("Número não encontrado");
        }

        throw new RuntimeException("Número não encontrado.");
    }

    public static void updateNum() {
        int index = getIndex();

        System.out.println("\nDigite o novo número: ");

        nums.set(index, new Numero(sc.nextInt()));
        sc.nextLine(); // Limpar Buffer

        System.out.println("\nNúmero atualizado com sucesso!");
    }

    public static void removeNum() {
        int index = getIndex();

        System.out.println("\nTem certeza que deseja remover?(s/n) ");
        String answer = sc.nextLine();

        switch (answer) {
            case "s", "sim" -> {
                nums.remove(index);
                System.out.println("\nNúmero removido com sucesso!");
            }
            case "n", "nao", "não" -> System.out.println("\nCancelando...");
            default -> throw new RuntimeException("\nInput inválido");
        }
    }

    public static void searchNum() {
        System.out.println("\nResultado: " + nums.get(getIndex()));
    }

    public static void showAverage() {
        isNumsEmpty();
        int total = 0;

        for (Numero n : nums) {
            total += n.getNum();
        }

        double media = (double) total / nums.size();

        System.out.printf("\nA média de números é: %.2f%n", media);
    }

    public static void showHighestLowestNum() {
        int highestNum = nums.get(0).getNum();
        int lowestNum = nums.get(0).getNum();

        for (int i = 1; i < nums.size(); i++) {
            int atual = nums.get(i).getNum();

            if (atual > highestNum) {
                highestNum = atual;
            }

            if (atual < lowestNum) {
                lowestNum = atual;
            }
        }

        System.out.printf("""
                Número mínimo: %d
                Número máximo: %d
                \n""", lowestNum, highestNum);
    }

    public static void sortList() {
        boolean isSorted = false;

        System.out.println("""
                Deseja ordenar a lista em:
                [1] - Crescente
                [2] - Decrescente
                
                [0] - Resetar
                """);
        int answer = sc.nextInt();
        sc.nextLine();

        switch (answer) {
            case 1 -> {
                controlNumsBack();

                nums.sort(Comparator.comparing(Numero::getNum)); // Ordena crescente
                System.out.println("\nNúmeros ordenados com sucesso!");
            }
            case 2 -> {
                controlNumsBack();

                nums.sort(Comparator.comparing(Numero::getNum).reversed()); // Ordena Decrescente
                System.out.println("\nNúmeros ordenados com sucesso!");
            }
            case 0 -> { // Reseta
                nums.clear();
                nums.addAll(numsBack);

                numsBack.clear();

                System.out.println("\nNúmeros resetados com sucesso!");
            }
            default -> throw new RuntimeException("Input inválido");
        }
    }

    public static void controlNumsBack() {
        if (contadorBack == 0) {
            numsBack.clear();
            numsBack.addAll(nums);

            ++contadorBack;
        }
    }

}
