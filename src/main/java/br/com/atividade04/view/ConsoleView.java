package br.com.atividade04.view;

import br.com.atividade04.controller.CotacaoController;
import br.com.atividade04.model.Cotacao;

import java.io.IOException;
import java.util.Scanner;

public class ConsoleView {

    private final CotacaoController controller;
    private final Scanner scanner;

    public ConsoleView() {
        this.controller = new CotacaoController();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("===== SISTEMA DE COTAÇÃO DE MOEDAS (MVC) =====");

        boolean continuar = true;

        while (continuar) {
            System.out.print("\nInforme o código da moeda (ex: USD, EUR, BTC): ");
            String codigo = scanner.nextLine();

            try {
                Cotacao cotacao = controller.buscarCotacao(codigo);
                System.out.println("\n--- Resultado ---");
                System.out.println(cotacao);
            } catch (IOException | InterruptedException e) {
                System.out.println("\nOcorreu um erro ao buscar a cotação:");
                System.out.println(e.getMessage());
            }

            System.out.print("\nDeseja realizar outra consulta? (S/N): ");
            String opcao = scanner.nextLine().trim().toUpperCase();
            if (!opcao.equals("S")) {
                continuar = false;
            }
        }

        System.out.println("\nEncerrando o sistema. Até mais!");
    }
}
