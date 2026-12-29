package com.example.syndicbackend.common.seeder;

import com.example.syndicbackend.common.enums.RoleCode;
import com.example.syndicbackend.common.enums.Status;
import com.example.syndicbackend.role.entity.Role;
import com.example.syndicbackend.role.repository.RoleRepository;
import com.example.syndicbackend.utilisateur.entity.Utilisateur;
import com.example.syndicbackend.utilisateur.repository.UtilisateurRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements ApplicationRunner {

    private final UtilisateurRepository  utilisateurRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder ;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        createUser(roleRepository.findByCode(RoleCode.ADMIN_SYNDIC.name()).get(),"youssef" , "mouha", "youss@gamail.com" , "abc123" , Status.ACTIVE);
        createUser(roleRepository.findByCode(RoleCode.AGENT_FINANCIER.name()).get(),"hassan" , "mouha", "hass@gamail.com" , "abc1234" , Status.ACTIVE);
        createUser(roleRepository.findByCode(RoleCode.GESTIONNAIRE.name()).get(),"hamza" , "mouha", "ham@gamail.com" , "abc12345" , Status.INACTIVE);

    }
    private void createUser(
            Role role,
            String name ,
            String famillyName ,
            String email ,
            String password ,
            Status status
    ){
        if (utilisateurRepository.existsByEmailIgnoreCase(email)) {
            log.info("User already exists: {}", email);
            return;
        }
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(name);
        utilisateur.setRole(role);
        utilisateur.setPrenom(famillyName);
        utilisateur.setEmail(email);
        utilisateur.setMotDePasseHash(passwordEncoder.encode(password));
        utilisateur.setStatut(status);
        utilisateurRepository.save(utilisateur);
    }
}
