package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;

@Controller
public class Formulario {

    @GetMapping("/")
    public String mostrar() {
        return "registro";
    }

    @PostMapping("/contraseña")
    public String procesar(@RequestParam String nombre,
                           @RequestParam String apellido,
                           @RequestParam String fechaNacimiento,
                           Model model) {

        @SuppressWarnings("unused")
		LocalDate fecha = LocalDate.parse(fechaNacimiento, DateTimeFormatter.ISO_DATE);

        Function<String[], String> generarClave = (datos) -> {
            String nom = datos[0];
            String ape = datos[1];
            LocalDate f = LocalDate.parse(datos[2], DateTimeFormatter.ISO_DATE);

            String dosLetras = nom.length() >= 2 ? nom.substring(0, 2) : nom;
            String primeraApe = ape.isEmpty() ? "" : ape.substring(0,1);
            String anio = String.valueOf(f.getYear());
            String ultimosDos = anio.substring(anio.length() - 2);
            int mes = f.getMonthValue();
            int dia = f.getDayOfMonth();

            return dosLetras.toUpperCase() + primeraApe.toUpperCase()
                    + ultimosDos + String.format("%02d", mes)
                    + String.format("%02d", dia);
        };

        String clave = generarClave.apply(new String[]{nombre, apellido, fechaNacimiento});
        model.addAttribute("tucontraseñaes", clave);

        return "contraseña";
    }
}
