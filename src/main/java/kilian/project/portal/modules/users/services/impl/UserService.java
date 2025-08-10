package kilian.project.portal.modules.users.services.impl;

import kilian.project.portal.modules.users.dtos.LoginRequest;
import kilian.project.portal.modules.users.dtos.LoginResponse;
import kilian.project.portal.modules.users.dtos.UserDTO;
import kilian.project.portal.modules.users.services.interfaces.UserServiceInterface;
import kilian.project.portal.services.BaseService;
import org.springframework.stereotype.Service;

@Service
public class UserService extends BaseService implements UserServiceInterface {

    @Override
    public LoginResponse login(LoginRequest request) {
        try {
            String email = request.getEmail();
            String password = request.getPassword();
            if(email != null && password != null) {
                String token = "random";
                UserDTO userDTO = new UserDTO(
                        1, "khanh.d.nguyen"
                );
                return new LoginResponse(token, userDTO);
            }else{
                throw new RuntimeException("Error user not found");
            }
        }catch (Exception e){
            throw new RuntimeException("Error in login");
        }
    }
}
