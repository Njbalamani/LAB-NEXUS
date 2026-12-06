package com.labnexus.config;

import com.labnexus.entity.Organization;
import com.labnexus.entity.Role;
import com.labnexus.entity.RoleName;
import com.labnexus.entity.UserAccount;
import com.labnexus.repository.OrganizationRepository;
import com.labnexus.repository.RoleRepository;
import com.labnexus.repository.UserRepository;
import java.util.Set;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(RoleRepository roleRepository, OrganizationRepository orgRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            for (RoleName rn : RoleName.values()) {
                roleRepository.findByName(rn).orElseGet(() -> {
                    Role r = new Role();
                    r.setName(rn);
                    return roleRepository.save(r);
                });
            }
            Organization org = orgRepo.findAll().stream().findFirst().orElseGet(() -> {
                Organization o = new Organization();
                o.setName("Default Lab Organization");
                o.setDescription("Seed organization");
                o.setActive(true);
                return orgRepo.save(o);
            });
            if (userRepo.findByEmail("admin@labnexus.local").isEmpty()) {
                UserAccount admin = new UserAccount();
                admin.setEmail("admin@labnexus.local");
                admin.setFullName("System Administrator");
                admin.setPasswordHash(encoder.encode("Admin@123"));
                admin.setOrganization(org);
                admin.setEnabled(true);
                Role superAdminRole = roleRepository.findByName(RoleName.SUPER_ADMIN).orElseThrow();
                admin.setRoles(Set.of(superAdminRole));
                userRepo.save(admin);
            }
        };
    }
}
