/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package linkedList;

import java.util.*;

public class LinkedListPruebas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList <String> nombres = new LinkedList<String>();
        int tam = 5;
        System.out.println("Escribe "+tam+" nombres");
        for (int i = 0; i < tam; i++)
        {
            nombres.add(sc.nextLine());
        }
        
        System.out.println("Tamaño: "+nombres.size());
        System.out.println("Nodo en la primera posición: "+nombres.getFirst());
        System.out.println("Nodo en la última posición: "+nombres.getLast());
        int pos = (int)(Math.random()*tam);
        System.out.println("Nodo en la posición "+pos+": "+nombres.get(pos));
        
        try
        {
            System.out.println("Nodo en la posición "+tam+": "+nombres.get(tam));
        }
        catch (IndexOutOfBoundsException e)
        {
            System.out.println("ERROR: La posición "+tam+" está fuera de rango");
        }
        System.out.println("Recorriendo la lista con for");
        for (int i = 0; i < nombres.size(); i++)
            System.out.println(nombres.get(i));
        System.out.println("Recorriendo la lista con Iterator");
        Iterator<String> it = nombres.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
        System.out.println("Recorriendo la lista con for desde el final al principio");
        for (int i = nombres.size()-1; i >= 0; i--)
            System.out.println(nombres.get(i));
            
        System.out.println("Recorriendo la lista con Iterator de forma inversa");
        it = nombres.descendingIterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
        System.out.println("Recorriendo la lista for each");
        for (String n: nombres) {
            System.out.println(n);
        }   
        System.out.println("No se puede recorrer la lista con for each"
                + " desde el final hasta el principio");
        
        
    }
    
}
