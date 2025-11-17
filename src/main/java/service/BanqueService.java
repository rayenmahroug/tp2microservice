package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import metier.Compte;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "BanqueWS")
public class BanqueService {

    @WebMethod(operationName = "conversion")
    public double conversion(@WebParam(name = "montant") double montant) {
        return montant * 3.3; // Exemple de conversion euro → dinar
    }

    @WebMethod(operationName = "getCompte")
    public Compte getCompte(@WebParam(name = "code") int code) {
        return new Compte(code, Math.random() * 8000, new Date());
    }

    @WebMethod(operationName = "getComptes")
    public List<Compte> getComptes() {
        List<Compte> comptes = new ArrayList<>();
        comptes.add(new Compte(1, 5000, new Date()));
        comptes.add(new Compte(2, 7500, new Date()));
        comptes.add(new Compte(3, 12000, new Date()));
        return comptes;
    }
}

