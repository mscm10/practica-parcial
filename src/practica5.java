import java.util.Scanner;

public class practica5 {

    
public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

    System.out.println("ingrese el tippo de poligono (triangulo, cuadrado, rectangulo) ");
    String poligono = input.nextLine();
 
    switch(poligono.toLowerCase()) {
        case "triangulo":
            System.out.println("ingrese la base del triangulo:");
            double base = input.nextDouble();
            System.out.println("ingrese la altura del triangulo:");
            double altura = input.nextDouble();
            double AreaT = (base * altura)/2;
            System.out.println("el area del triangulo es: " + AreaT);
            break;
        case " cuadrado":
        System.out.println("ingrese el lado del cuadrado:");
           double lado = input.nextDouble();
           double AreaC = lado * lado;
           System.out.println("el area del cuadrado es: " + AreaC);
           break;
           case "rectangulo":
           System.out.println("ingrese la base del rectangulo:");
           double baseR = input.nextDouble();
           System.out.println("ingrese la altura del rectangulo:");
           double alturaR = input.nextDouble();
           double AreaR = baseR * alturaR;
           System.out.println("el area del rectangulo es:" + AreaR );      
            break;  
    
        default:
            break;
        }

        input.close();
    }
}