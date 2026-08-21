package com.project.logBookApp.service;

import com.project.logBookApp.entity.User;
import com.project.logBookApp.repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if(user!=null){
                UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                        .username(user.getUserName())
                        .password(user.getPassword())
                        .roles(user.getRoles().toArray(new String[0]))
                        .build();
                return userDetails;
        }
        throw new UsernameNotFoundException("User Not Found");
    }

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        User user = userRepository.findByUsername(username);
//        if(user!=null){
//                UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
//                        .username(user.getUserName())
//                        .password(user.getPassword())
//                        .roles(user.getRoles().toArray(new String[0]))
//                        .build();
//                return userDetails;
//        }
//        throw new UsernameNotFoundException("User Not Found");
//    }


}
