package io.feyzaaydin.project.library.menu.admin.user;

import io.feyzaaydin.project.library.menu.generic.ConsoleReader;
import io.feyzaaydin.project.library.menu.generic.Menu;
import io.feyzaaydin.project.library.menu.generic.MenuName;
import io.feyzaaydin.project.library.repo.user.Customer;
import io.feyzaaydin.project.library.service.UserService;
import io.feyzaaydin.project.library.system.SystemContext;

import java.util.Optional;

import static io.feyzaaydin.project.library.menu.admin.user.ViewUserMenu.USER_ID;

public class DeleteUserMenu extends Menu {

    public DeleteUserMenu(UserService userService) {
        super("Delete user", userService);
    }

    @Override
    public MenuName execute() {
        printTitle();
        String userId = SystemContext.getProperty(USER_ID);
        Optional<Customer> customerOptional = getUserService().getById(Integer.valueOf(userId));
        Customer customer = customerOptional.orElseThrow();

        getUserService().deleteUserByUserId(customer.getId());
        System.out.printf("User %s is successfully deleted. %n", customer.getId());
        println("Press ENTER to continue");
        SystemContext.removeProperty(USER_ID);
        ConsoleReader.readLine();
        return MenuName.ADMIN_MAIN_MENU;
    }

}

