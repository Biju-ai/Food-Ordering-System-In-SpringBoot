package com._sem.e_comm_for_5sem.service;

import com._sem.e_comm_for_5sem.dto.Request.AddressRequest;
import com._sem.e_comm_for_5sem.dto.Request.LoginDto;
import com._sem.e_comm_for_5sem.dto.Request.UserDeleteById;
import com._sem.e_comm_for_5sem.dto.Request.UserDetailRequest;
import com._sem.e_comm_for_5sem.dto.Responce.LoginResponce;
import com._sem.e_comm_for_5sem.dto.Responce.ModifyUserdetail;
import com._sem.e_comm_for_5sem.dto.Responce.UserList;
import com._sem.e_comm_for_5sem.entity.Address;
import com._sem.e_comm_for_5sem.entity.UserLogin;
import com._sem.e_comm_for_5sem.repo.AddressRepo;
import com._sem.e_comm_for_5sem.repo.UserRepository;
import com._sem.e_comm_for_5sem.util.UserApi.ApiResponce;
import com._sem.e_comm_for_5sem.util.UserApi.RequestApi;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com._sem.e_comm_for_5sem.util.UserApi.RequestApi.success;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JWTService jwtService;
    private final AddressRepo addressRepo;


    public UserService(UserRepository userRepository, AuthenticationManager authenticationManager, BCryptPasswordEncoder bCryptPasswordEncoder, JWTService jwtService, AddressRepo addressRepo) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.jwtService = jwtService;
        this.addressRepo = addressRepo;
    }

    public ResponseEntity<?> insertUser(UserDetailRequest userDetailRequest) {
        UserLogin userLogin = new UserLogin();
        userLogin.setFirstname(userDetailRequest.getFirstname());
        userLogin.setLastname(userDetailRequest.getLastname());
        userLogin.setPassword(bCryptPasswordEncoder.encode(userDetailRequest.getPassword()));
        userLogin.setEmail(userDetailRequest.getEmail());
        userLogin.setGender(userDetailRequest.getGender());
        userLogin.setPhonenumber(userDetailRequest.getPhonenumber());
        userLogin.setDateofbirth(userDetailRequest.getDateofbirth());
        userLogin.setAdmin(false);
        UserLogin login = userRepository.save(userLogin);
        if (login != null) {
            return new ResponseEntity<>("the data has inserted 'successfully' ", HttpStatus.OK);
        }
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ApiResponce<?> UserList() {
        List<UserLogin> userLogins = userRepository.findAll();
        List<UserList> userLists = new ArrayList<>();
        for (UserLogin userLogin : userLogins) {
            UserList userList = new UserList();
            userList.setId(userLogin.getId());
            userList.setFirstname(userLogin.getFirstname());
            userList.setLastname(userLogin.getLastname());
            userList.setEmail(userLogin.getEmail());
            userList.setGender(userLogin.getGender());
            userList.setPhonenumber(userLogin.getPhonenumber());
            userList.setDateofbirth(userLogin.getDateofbirth());
            userLists.add(userList);
        }

        if (!userLists.isEmpty()) {
            return RequestApi.success(1, "success", userLists);
        }
        return RequestApi.error(0, "Fail");
    }

    public ApiResponce<?> deleteUser(UserDeleteById userDeleteById) {
        Long id = userDeleteById.getId();
        Optional<UserLogin> userLogin = userRepository.findById(id);
        if (userLogin.isPresent()) {
            userRepository.deleteById(id);
            return RequestApi.success(1, "The data has been deleted successfully");
        }
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ApiResponce<?> updateUser(ModifyUserdetail modifyUserdetail) {
        long id = modifyUserdetail.getId();
        Optional<UserLogin> userLogin = userRepository.findById(id);

        if (userLogin.isPresent()) {
            UserLogin userLogin1 = userLogin.get();

            //modify the user details

            userLogin1.setFirstname(modifyUserdetail.getFirstname());
            userLogin1.setLastname(modifyUserdetail.getLastname());
            userLogin1.setEmail(modifyUserdetail.getEmail());
            userLogin1.setGender(modifyUserdetail.getGender());
            userLogin1.setPhonenumber(modifyUserdetail.getPhonenumber());
            userLogin1.setDateofbirth(modifyUserdetail.getDateofbirth());
            userRepository.save(userLogin1);
            return RequestApi.success(1, "The data has been updated successfully");
        }
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
    }


    public ApiResponce<?> login(LoginDto loginDto) {
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtService.generateToken(userDetails);

            LoginResponce loginResponce = new LoginResponce();
            loginResponce.setToken(token);
            loginResponce.setRole(jwtService.extractRole(token));

            return RequestApi.success(1, "The login successfully", loginResponce);
        } catch (BadCredentialsException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
    }


    public ApiResponce<?> profile(Principal principal) {
        UserLogin userLogin = userRepository.findByEmail(principal.getName());
        if(userLogin == null){
            return RequestApi.error(0, "error not found");
        }
        else{
            return RequestApi.success(1, "success", userLogin);
        }
    }

    public ApiResponce<?> address(AddressRequest addressRequest,Principal principal) {
        UserLogin userLogin = userRepository.findByEmail(principal.getName());
        if(userLogin == null){
            return  RequestApi.error(0, " user error not found");
        }
        Address address = new Address();
        address.setTablenumber(addressRequest.getTablenumber());
        address.setPhonenumber(addressRequest.getPhonenumber());
        address.setUserLogin(userLogin);
        addressRepo.save(address);
        return RequestApi.success(1, "Save table number ");
    }

}
