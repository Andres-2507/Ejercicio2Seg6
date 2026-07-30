package com.mycompany.punto11pagina132;

public class Main {
    public static void main (String args[]) {
    String[] palabras = {"Física","Espacio","Tiempo"};
    ArtículoCientífico artículo = new ArtículoCientífico("La teoría especial de la relatividad", "Albert Einstein" ,palabras, "Canales de Física", 1913, "Las leyes de la física son las mismas en todos los sistemas de ref rencia inerciales.");
    artículo.imprimir();
    }
}

