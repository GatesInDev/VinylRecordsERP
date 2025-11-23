package presentation.menu;

import java.util.ArrayList;

/**
 * Main menu of the application
 */
public class MenuPrincipal {

    public static int exibir() {
        ArrayList<String> opcoes = new ArrayList<>();
        opcoes.add("Manage Artists");
        opcoes.add("Manage Vinyl Records");
        opcoes.add("Manage Customers");
        opcoes.add("Manage Stock");
        opcoes.add("Perform Sale");
        opcoes.add("View Sales");
        opcoes.add("Exit");
        Menu menu = new Menu("Vinyl Records ERP - Main Menu", opcoes);
        return menu.exibir();
    }
}
