
package com.immobilier.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Cette classe intercepte TOUTES les erreurs metier (RuntimeException)
// levees dans les Service (ex: RG9 "montant depasse", RG6 "bien deja vendu"...)
// et renvoie un message clair (400) au lieu d'un 500 generique
@RestControllerAdvice
public class GestionnaireErreurs {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> gererErreurMetier(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}