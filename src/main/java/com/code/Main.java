package com.code;

import com.code.geometry.Circle;
import com.code.geometry.Square;
import com.code.geometry.Triangle;
import com.code.utills.GeometryUtils;

public class Main {
    public static void main(String[] args) {

        Square square = new Square(1.0);
        Circle circle = new Circle(2.0,5);
        Triangle triangle = new Triangle(3.0, 4.0, 5.0);

        GeometryUtils.showGeometryType(new Circle(2, 3));
        System.out.println(square.area());
        System.out.println(circle.area());
        System.out.println(triangle.area());

        square.draw();
    }
}