/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package co.unicauca.lab1figures;

import co.unicauca.lab1figures.domain.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author juan
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Figure cir = new Circle((float) 3.5);
       Figure tri = new Triangle(1.2,1.5,2.1);
       Figure cua = new Square(2.3);

       List<Figure> figures = new ArrayList<>();
       figures.add(cir);
       figures.add(tri);
       figures.add(cua);

        for (Figure figure : figures) {
            System.out.println("Area :" +figure.calculateArea());
            System.out.println("Perimetro :"+figure.calculatePerimeter());
    }
    }
}
