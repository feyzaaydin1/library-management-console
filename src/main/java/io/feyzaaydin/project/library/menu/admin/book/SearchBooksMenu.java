package io.feyzaaydin.project.library.menu.admin.book;

import io.feyzaaydin.project.library.menu.generic.BookMenu;
import io.feyzaaydin.project.library.menu.generic.MenuName;
import io.feyzaaydin.project.library.repo.book.Book;
import io.feyzaaydin.project.library.service.BookService;
import io.feyzaaydin.project.library.system.SystemContext;

import java.util.List;

import static io.feyzaaydin.project.library.menu.admin.book.ViewBookMenu.BOOK_ID;

public class SearchBooksMenu extends BookMenu {

    public SearchBooksMenu(BookService bookService) {
        super("Search books", bookService);
    }

    @Override
    public MenuName execute() {
        printTitle();
        String searchTerm = printAndGet("Enter search term:");

        List<Book> books = getBookService().searchBooks(searchTerm);

        if (books.isEmpty()) {
            println("No books found, please try again");
            return execute();
        } else {
            showBooks(books);

            String choice = printAndGet("Enter book ID to see or 'X' to go back to main menu:");

            if ("X".equalsIgnoreCase(choice)) {
                return MenuName.ADMIN_MAIN_MENU;
            } else {
                boolean idExists = books.stream().anyMatch(c -> c.getId().toString().equals(choice));

                if (idExists) {
                    SystemContext.addProperty(BOOK_ID, choice);
                    return MenuName.ADMIN_VIEW_BOOK;
                } else {
                    return execute();
                }
            }
        }
    }
}

