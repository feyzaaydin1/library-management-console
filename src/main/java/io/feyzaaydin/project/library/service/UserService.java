package io.feyzaaydin.project.library.service;

import io.feyzaaydin.project.library.repo.user.Customer;
import io.feyzaaydin.project.library.repo.user.SystemUser;

import java.util.List;
import java.util.Optional;

public interface UserService {

    Optional<SystemUser> getByUsernameAndPassword(String username, String password);

    void createUser(SystemUser user);

    void deleteUserByUserId(Integer userId);

    List<Customer> searchUsers(String searchTerm);

    Optional<Customer> getById(Integer userId);

    void updateUser(Customer updatedCustomer);
}

