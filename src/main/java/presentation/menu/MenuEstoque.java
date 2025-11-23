package presentation.menu;

import java.util.ArrayList;

/**
 * Menu for stock management operations
 */
public class MenuEstoque {

    public static int exibir() {
        ArrayList<String> opcoes = new ArrayList<>();
        opcoes.add("Add Stock");
        opcoes.add("View Stock Status");
        opcoes.add("Back to Main Menu");
        Menu menu = new Menu("Stock Management", opcoes);
        return menu.exibir();
    }
}
