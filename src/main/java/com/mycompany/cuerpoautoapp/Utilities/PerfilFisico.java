/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cuerpoautoapp.Utilities;

/**
 *
 * @author Hector
 */
public record PerfilFisico(double peso, double altura, int edad, String sexo) {

    // IMC
    public double imc() {
        return peso / (altura * altura);
    }

    public String categoriaIMC() {
        double imc = imc();
        if (imc < 18.5) return "BAJO_PESO";
        if (imc < 25.0) return "NORMAL";
        if (imc < 30.0) return "SOBREPESO";
        return "OBESIDAD";
    }

    // Tasa Metabólica Basal (Mifflin-St Jeor)
    public double tmb() {
        if (sexo.equalsIgnoreCase("H")) {
            return 10 * peso + 6.25 * (altura * 100) - 5 * edad + 5;
        } else {
            return 10 * peso + 6.25 * (altura * 100) - 5 * edad - 161;
        }
    }

    // Peso ideal aproximado (Devine)
    public double pesoIdeal() {
        double altCm = altura * 100;
        if (sexo.equalsIgnoreCase("H")) {
            return 50 + 2.3 * ((altCm - 152.4) / 2.54);
        } else {
            return 45.5 + 2.3 * ((altCm - 152.4) / 2.54);
        }
    }

    public double diferenciaPesoIdeal() {
        return peso - pesoIdeal();
    }

    // Clasificación de edad deportiva
    public String grupoEdad() {
        if (edad < 18)  return "JUVENIL";
        if (edad < 30)  return "JOVEN";
        if (edad < 45)  return "ADULTO";
        if (edad < 60)  return "ADULTO_MAYOR";
        return "SENIOR";
    }

    public String etiquetaIMC() {
        return switch (categoriaIMC()) {
            case "BAJO_PESO"  -> "Bajo peso";
            case "NORMAL"     -> "Normal";
            case "SOBREPESO"  -> "Sobrepeso";
            default           -> "Obesidad";
        };
    }
}
