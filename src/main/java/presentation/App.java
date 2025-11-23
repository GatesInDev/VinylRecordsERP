package presentation;

import infrastructure.teclado.Teclado;
import infrastructure.video.Video;
import presentation.features.*;

/**
 * Apresentação simples em console (menu) para testar a aplicação
 * Segue práticas de separação de camadas: presentation -> application -> infrastructure
 */
public class App {

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            Video.cabecalho("Vinyl Records ERP - Menu Básico");
            Video.mensagem("1 - Criar");
            Video.mensagem("2 - Listar");
            Video.mensagem("3- Atualizar");
            Video.mensagem("4- Deletar");
            Video.mensagem("0 - Sair");
            Video.rodape("OPÇOES DO SISTEMA");
            Video.mensagem("Escolha uma opção: ");

            String option = Teclado.readString();
            switch (option) {
                case "1":
                    menuCriar.switchCriar(Teclado.readString("Teste:"));
                    break;

                case "2":
                    menuListar.switchListar(Teclado.readString("Teste:"));
                    break;
                case "3":
                    menuAtualizar.switchAtualizar(Teclado.readString("Teste:"));
                    break;
                case "4":
                    menuDeletar.switchDeletar(Teclado.readString("Teste:"));
                    break;
                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        System.out.println("Aplicação finalizada.");
    }

}
