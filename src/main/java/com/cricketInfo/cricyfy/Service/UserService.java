package com.cricketInfo.cricyfy.Service;


import com.cricketInfo.cricyfy.Modules.User;
import com.cricketInfo.cricyfy.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    public User createuser(User user){
        return userRepository.save(user);
    }
    public User getUser(Long id){
        return userRepository.findById(id).orElseThrow(()-> new RuntimeException("Fist Insert it because this is volatile memory"));
    }

}
