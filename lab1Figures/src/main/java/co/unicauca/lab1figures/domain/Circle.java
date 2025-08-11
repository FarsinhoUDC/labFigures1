
package co.unicauca.lab1figures.domain;

/**
 *
 * @author juan
 */
public class Circle implements Figure{
    private float radius;

    public Circle(float radius) {
        this.radius = radius;
    }

    public Circle() {
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius*radius;
    }

    @Override
    public double calculatePerimeter() {
       return Math.PI*radius*2; 
    }
}
