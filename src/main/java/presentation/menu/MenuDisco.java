package presentation.menu;

import java.util.ArrayList;

/**
 * Menu for vinyl records management operations
 */
public class MenuDisco {

    public static int exibir() {
        ArrayList<String> opcoes = new ArrayList<>();
        opcoes.add("Register Vinyl Record");
        opcoes.add("List All Vinyl Records");
        opcoes.add("Back to Main Menu");
        Menu menu = new Menu("Vinyl Records Management", opcoes);
        return menu.exibir();
    }
}
