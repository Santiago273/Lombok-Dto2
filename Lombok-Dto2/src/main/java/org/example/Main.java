package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //CREO UN OBJETO CON CONSTRUCTOR CON DATOS.
        System.out.println("Instanciando constructor lleno");
        Usuario usuario1 = new Usuario(1,"Jorge", "jorge@ejemplo.com");
        System.out.println("Nombre: " + usuario1.getNombre());
        System.out.println("Email: " + usuario1.getEmail());

        System.out.println("------------------------------");

        //CREO OBJETO CON CONSTRUCTOR VACIO
        System.out.println("Inscanciando constructor vacío");
        Usuario usuario2 = new Usuario();
        //ASIGNO VALORES A USUARIO 2
        usuario2.setNombre("Raul");
        usuario2.setEmail("raul@ejemplo.com");

        System.out.println("Nombre: " + usuario2.getNombre());
        System.out.println("Email: " + usuario2.getEmail());
    }
}