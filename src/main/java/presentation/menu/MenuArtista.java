package presentation.menu;

import java.util.ArrayList;

/**
 * Menu for artist management operations
 */
public class MenuArtista {

    public static int exibir() {
        ArrayList<String> opcoes = new ArrayList<>();
        opcoes.add("Register Artist");
        opcoes.add("List All Artists");
        opcoes.add("Back to Main Menu");
        Menu menu = new Menu("Artist Management", opcoes);
        return menu.exibir();
    }
}
