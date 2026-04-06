package ecommerce.auth.services;

import ecommerce.auth.models.UsersModel;
import ecommerce.auth.repositories.LoginRepository;
import ecommerce.auth.security.JwtTokenUtil;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class LoginCredentialsService implements UserDetailsService {

    @Autowired
    private LoginRepository loginRepository;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UsersModel usersModel = loginRepository.findByEmail(email);
        if (usersModel == null) {
            throw new UsernameNotFoundException("Invalid Email Address");
        }
        List<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>();
        grantedAuthorities.add(new SimpleGrantedAuthority(usersModel.getRole()));
        return new User(usersModel.getEmail(), usersModel.getPassword(), grantedAuthorities);
    }
}
