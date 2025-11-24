package presentation;

import application.services.*;
import infrastructure.repositories.*;
import infrastructure.teclado.Teclado;
import infrastructure.video.Video;
import presentation.features.*;

/**
 * Apresentação simples em console (menu) para testar a aplicação
 * Segue práticas de separação de camadas: presentation -> application -> infrastructure
 */
public class App {

    public static void menu(String tipagem) {
        Video.cabecalho("Menu de " + tipagem);
        Video.mensagem("1 - ARTISTA");
        Video.mensagem("2 - CLIENTE");
        Video.mensagem("3 - DISCO DE VINIL");
        Video.mensagem("4- PEDIDO");
    }

    public static void main(String[] args) {

        boolean running = true;
        ArtistService serviceArtist = new ArtistService(new ArtistRepository());
        CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
        VinylRecordsService serviceVinylRecords = new VinylRecordsService(new VinylRecordsRepository(),serviceArtist);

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
                    
                    menu("Criação");
                    menuCriar.switchCriar(Teclado.readString("Opção de Criação:"), 
                    serviceArtist, 
                    serviceCustomer, 
                    serviceVinylRecords);
                    Video.barraProgresso(100, 8);

                    break;

                case "2":
                    menu("Listagem");
                    menuListar.switchListar(Teclado.readString("Opção de Listagem:"), 
                    serviceArtist,
                    serviceCustomer,
                    serviceVinylRecords);
                    Video.pausa();
                    break;
                case "3":
                    menu("Atualização");
                    menuAtualizar.switchAtualizar(Teclado.readString("Opção de Atualização:"),
                    serviceArtist, 
                    serviceCustomer, 
                    serviceVinylRecords);
                    Video.barraProgresso(100, 8);
                    break;
                case "4":
                    menu("Exclusão");
                    menuDeletar.switchDeletar(Teclado.readString("Opção de Exclusão:"), 
                    serviceArtist, 
                    serviceCustomer,
                    serviceVinylRecords);
                    Video.barraProgresso(100, 8);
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
