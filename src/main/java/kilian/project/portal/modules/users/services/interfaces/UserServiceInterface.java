package kilian.project.portal.modules.users.services.interfaces;

import kilian.project.portal.modules.users.dtos.LoginRequest;
import kilian.project.portal.modules.users.dtos.LoginResponse;

public interface UserServiceInterface {
    LoginResponse login(LoginRequest request);
}
