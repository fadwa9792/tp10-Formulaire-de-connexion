package ma.fstg.security.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/connexion")
    public String afficherPageConnexion() {
        return "connexion";
    }

    @GetMapping("/accueil")
    public String afficherAccueil() {
        return "accueil";
    }

    @GetMapping("/admin-zone/dashboard")
    public String tableauAdmin() {
        return "admin-espace";
    }

    @GetMapping("/user-zone/dashboard")
    public String espaceUtilisateur() {
        return "utilisateur-espace";
    }
}