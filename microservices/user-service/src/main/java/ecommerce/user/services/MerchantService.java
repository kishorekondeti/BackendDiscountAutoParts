package ecommerce.user.services;

import ecommerce.user.models.MerchantModel;
import ecommerce.user.models.UsersModel;
import ecommerce.user.repositories.LoginRepository;
import ecommerce.user.repositories.MerchantRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class MerchantService {

    @Autowired
    private MerchantRepository merchantRepository;
    @Autowired
    private LoginRepository loginRepository;

    public String addMerchant(MerchantModel merchantModel) {
        List<MerchantModel> merchantModelsList =
                merchantRepository.findByEmailOrPhone(merchantModel.getEmail(), merchantModel.getPhone());
        if (merchantModelsList.size() > 0) {
            return "Duplicate Merchant Details";
        }
        UsersModel credentialsModel = new UsersModel();
        credentialsModel.setEmail(merchantModel.getEmail());
        credentialsModel.setPassword(new BCryptPasswordEncoder().encode(merchantModel.getPassword()));
        credentialsModel.setRole("ROLE_MERCHANT");
        loginRepository.save(credentialsModel);

        UsersModel credentialsModel2 = loginRepository.findByEmail(merchantModel.getEmail());
        merchantModel.setLoginCredentialsModel(credentialsModel2);
        merchantRepository.save(merchantModel);
        return "Merchant Added Successfully";
    }

    public List<MerchantModel> viewMerchants() {
        return merchantRepository.findAll();
    }
}
