/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap;
import java.util.HashMap;
/**
 *
 * @author dcobo
 */
public class TareaHashMap {

    public static void main(String[] args) {
        
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        
        // Informacion personal
        informacionPersonal.put("Nombre", "Dario Cobos");
        informacionPersonal.put("Edad", 30);
        informacionPersonal.put("Ciudad", "Quito");
        
        // Acceder al valor de "ciudad" y cambiarlo
        informacionPersonal.put("Ciudad", "Latacunga");
        
        // Agregar una nueva clave-valor para profesion
        informacionPersonal.put("Profesion", "Ingeniero Electrico");
        
        // Verificar si existe telefono
        if (!informacionPersonal.containsKey("Telefono")) {
            // Si no existe, agregarla con putIfAbsent
            informacionPersonal.putIfAbsent("Telefono", "0961105113");
        }
        // Eliminar la clave edad
        informacionPersonal.remove("Edad");
        
        System.out.println("Informacion Personal");
        System.out.println(informacionPersonal);
        
    }
}