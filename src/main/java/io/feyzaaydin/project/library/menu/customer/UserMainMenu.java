package io.feyzaaydin.project.library.menu.customer;

import io.feyzaaydin.project.library.menu.generic.Menu;
import io.feyzaaydin.project.library.menu.generic.MenuName;
import io.feyzaaydin.project.library.menu.generic.MenuOption;

import java.util.List;

public class UserMainMenu extends Menu {

    public UserMainMenu() {
        super("User Main Menu");
        setOptions(List.of(
                new MenuOption("P", "My Profile", MenuName.MY_PROFILE),
                new MenuOption("B", "Borrow Book", MenuName.BORROW_BOOK),
                new MenuOption("R", "Return Book", MenuName.RETURN_BOOK),
                new MenuOption("O", "Log off", MenuName.LOG_OFF)));
    }

}

