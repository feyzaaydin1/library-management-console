package io.feyzaaydin.project.library.menu.admin.user;

import io.feyzaaydin.project.library.menu.generic.MenuName;
import io.feyzaaydin.project.library.menu.generic.UserMenu;
import io.feyzaaydin.project.library.service.UserService;
import io.feyzaaydin.project.library.system.SystemContext;

import static io.feyzaaydin.project.library.menu.admin.user.ViewUserMenu.USER_ID;

public class EditUserMenu extends UserMenu {

    public EditUserMenu(UserService userService) {
        super("Edit user", userService);
    }

    @Override
    public MenuName execute() {
        printTitle();
        String userId = SystemContext.getProperty(USER_ID);
        editUser(Integer.valueOf(userId));
        SystemContext.removeProperty(USER_ID);
        return MenuName.ADMIN_MAIN_MENU;
    }

}

