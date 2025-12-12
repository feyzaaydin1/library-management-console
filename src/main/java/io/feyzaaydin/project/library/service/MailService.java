package io.feyzaaydin.project.library.service;

import io.feyzaaydin.project.library.repo.user.SystemUser;

public interface MailService {

    void sendUserUpdatedMail(SystemUser user);
    void sendUserCreatedMail(SystemUser user);
}

