package com.example.ecom_application.Service;

import com.example.ecom_application.Repository.UserRepository;
import com.example.ecom_application.dto.AddressDTO;
import com.example.ecom_application.dto.UserRequest;
import com.example.ecom_application.dto.UserResponse;
import com.example.ecom_application.model.Address;
import com.example.ecom_application.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service

public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserResponse> getUsers() {
        List<User> userList= userRepository.findAll();
        List<UserResponse> userResponses = new ArrayList<>();
        for (User user : userList) {
            UserResponse userResponse = userToUserResponse(user);
            userResponses.add(userResponse);
        }
        return userResponses;


        ///  or by using streams
        /*
        * return userRepository.findAll().stream().map(this::userToUserResponse).toList();
        *
        * */
    }
    public void addUser(UserRequest userRequest) {
        User user = new User();
        updateUserFromRequest(user,userRequest);
        userRepository.save(user);
    }


    public Optional<UserResponse> getUser(long id) {
      return userRepository.findById(id).map(this::userToUserResponse);
    }
    public String updateUser(long id,UserRequest newUserRequest) {
       User user=userRepository.findById(id).orElse(null);
       if(user==null) {
            return "User not found";
       }
      updateUserFromRequest(user,newUserRequest);
       userRepository.save(user);
       return "User updated successfully";
    }
    public String deleteUser(long id) {
        User user=userRepository.findById(id).orElse(null);
        if(user==null)
        {
            return "User not found";
        }
        userRepository.delete(user);
        return "User deleted successfully";
    }

    public UserRequest getUserWithName(String firstName, String lastName) {
        return  userRepository.findByFirstNameAndLastName(firstName,lastName);
    }

    private void updateUserFromRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhoneNumber(userRequest.getPhoneNumber());
        user.setRole(userRequest.getRole());
        if(userRequest.getAddress()!=null)
        {
            Address address = new Address();

            address.setCity(userRequest.getAddress().getCity());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setStreet(userRequest.getAddress().getStreet());
            address.setZipcode(userRequest.getAddress().getZipcode());
            address.setState(userRequest.getAddress().getState());
            user.setAddress(address);
        }
    }

    private UserResponse userToUserResponse(User user) {
        UserResponse userResponse = new UserResponse();
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhoneNumber(user.getPhoneNumber());
        userResponse.setRole(user.getRole());

        if(user.getAddress() != null)
        {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setZipcode(user.getAddress().getZipcode());
            addressDTO.setState(user.getAddress().getState());
            userResponse.setAddress(addressDTO);
        }
        return userResponse;
    }


}
