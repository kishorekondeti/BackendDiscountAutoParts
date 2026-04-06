package ecommerce.discount.services;

import ecommerce.discount.models.UsersModel;
import ecommerce.discount.repositories.LoginRepository;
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
    @Autowired private LoginRepository loginRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UsersModel usersModel = loginRepository.findByEmail(email);
        if (usersModel == null) throw new UsernameNotFoundException("Invalid Email Address");
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(usersModel.getRole()));
        return new User(usersModel.getEmail(), usersModel.getPassword(), authorities);
    }
}
