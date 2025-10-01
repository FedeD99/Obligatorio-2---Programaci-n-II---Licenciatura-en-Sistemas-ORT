/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaz;

import dominio.*;
import java.util.*;
import javax.swing.*;

/**
 *
 * @author feded
 */
public class Interfaz {
    
    public static boolean validarString(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
    
    public static boolean validarCedula(String cedula){
        boolean valida = false;
        if(cedula.matches("\\d{6,7}-\\d")){
            valida = true;
        }
        return valida;
    }
    
    public static boolean validarCelular(String celular) {
        boolean valido = false;
        if(celular.matches("\\d{9}")){
            valido = true;
        }
        return valido;
    }
    
    public static <T> void llenarLista(Map<?, T> mapa, JList<T> lista) {
        T[] array = (T[]) mapa.values().toArray();
        lista.setListData(array);
    }
    
    public static void llenarListaEstadia(Estadia[] estadiasActivas, JList<Estadia> lista) {        
        lista.setListData(estadiasActivas);
    }

    public static void llenarListaVehiEntrada(Map<String, Vehiculo> mapaVehi, JList<Vehiculo> lista) {
        List<Vehiculo> listaVehi = new ArrayList<>();
        for (String clave : mapaVehi.keySet()) {            
            Vehiculo v = mapaVehi.get(clave);
            if (!v.getAdentro()){
                listaVehi.add(v);
            }                            
        }
        Vehiculo[] arrayVehi = listaVehi.toArray(new Vehiculo[0]);
        lista.setListData(arrayVehi);
    }
    
    public static boolean validarNumero(String mensaje) {
        boolean ok = false;
        try {
            int numero = Integer.parseInt(mensaje);
            ok = true;
        }
        catch (NumberFormatException  e) {            
            
        }
        return ok;
    }
    
}
