package ma.fstg.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails manager = User.withUsername("manager")
                .password("{noop}pass123")
                .roles("MANAGER")
                .build();

        UserDetails client = User.withUsername("client")
                .password("{noop}pass321")
                .roles("CLIENT")
                .build();

        return new InMemoryUserDetailsManager(manager, client);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/connexion", "/styles/**").permitAll()
                        .requestMatchers("/admin-zone/**").hasRole("MANAGER")
                        .requestMatchers("/user-zone/**").hasAnyRole("CLIENT", "MANAGER")
                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/connexion")
                        .loginProcessingUrl("/process-login")
                        .defaultSuccessUrl("/accueil", true)
                        .failureUrl("/connexion?error=true")
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/deconnexion")
                        .logoutSuccessUrl("/connexion?logout=true")
                        .permitAll()
                );

        return http.build();
    }
}