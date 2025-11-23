package presentation.menu;

import java.util.ArrayList;

/**
 * Menu for customer management operations
 */
public class MenuCliente {

    public static int exibir() {
        ArrayList<String> opcoes = new ArrayList<>();
        opcoes.add("Register Customer");
        opcoes.add("List All Customers");
        opcoes.add("Back to Main Menu");
        Menu menu = new Menu("Customer Management", opcoes);
        return menu.exibir();
    }
}
