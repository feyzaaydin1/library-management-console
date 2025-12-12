package io.feyzaaydin.project.library.menu.admin.user;

import io.feyzaaydin.project.library.menu.generic.MenuName;
import io.feyzaaydin.project.library.menu.generic.MenuOption;
import io.feyzaaydin.project.library.menu.generic.UserMenu;
import io.feyzaaydin.project.library.service.UserService;
import io.feyzaaydin.project.library.system.SystemContext;

import java.util.List;

public class ViewUserMenu extends UserMenu {

    public static final String USER_ID = "USER_ID";

    public ViewUserMenu(UserService userService) {
        super("View user", userService);
        setOptions(List.of(
                new MenuOption("E", "Edit user", MenuName.ADMIN_EDIT_USER),
                new MenuOption("D", "Delete user", MenuName.ADMIN_DELETE_USER),
                new MenuOption("M", "Back to main menu", MenuName.ADMIN_MAIN_MENU)));
    }

    @Override
    public MenuName execute() {
        printTitle();
        String userId = SystemContext.getProperty(USER_ID);
        viewUser(Integer.valueOf(userId));
        return run();
    }

}

