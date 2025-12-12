package io.feyzaaydin.project.library.menu.admin.user;

import io.feyzaaydin.project.library.menu.generic.ConsoleReader;
import io.feyzaaydin.project.library.menu.generic.Menu;
import io.feyzaaydin.project.library.menu.generic.MenuName;
import io.feyzaaydin.project.library.repo.user.Customer;
import io.feyzaaydin.project.library.service.UserService;

public class CreateUserMenu extends Menu {

    public CreateUserMenu(UserService userService) {
        super("Create user", userService);
    }

    @Override
    public MenuName execute() {
        printTitle();

        String username = printAndGet("Username: ");
        String password = printAndGet("Password: ");
        String firstName = printAndGet("FirstName: ");
        String lastName = printAndGet("LastName: ");
        String address = printAndGet("Address: ");
        String postcode = printAndGet("Postcode: ");
        String city = printAndGet("City: ");
        String email = printAndGet("Email: ");

        Customer newCustomer = new Customer(null,
                username, password, firstName,
                lastName,
                address,
                postcode,
                city,
                email);

        getUserService().createUser(newCustomer);
        System.out.println();
        println("User is successfully created");
        println("Press ENTER to continue");
        ConsoleReader.readLine();
        return MenuName.ADMIN_MAIN_MENU;
    }

}

