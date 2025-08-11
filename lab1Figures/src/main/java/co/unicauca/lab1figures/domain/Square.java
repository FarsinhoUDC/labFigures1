/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.lab1figures.domain;

/**
 *
 * @author juan
 */
public class Square implements Figure{
     private double side;

    public Square(double side){
        this.side = side;
    }

    public Square() {
    }

    @Override
    public double calculateArea() {
        return side*side;
    }

    @Override
    public double calculatePerimeter() {
        return side+side+side+side;
    }
}
