package org.example;


public class Main {
    public static void main(String[] args) {
        // Prueba de colores a código rgb
        System.out.println(rgb(255,255,255));
        System.out.println(rgb(148,0,211));
        System.out.println(rgb(-20, 275, 125));
        // Test 4
        System.out.println("RGB: " + rgb(50 , 80, 25));
        // Test 5
        System.out.println("324: " + transform(324));
        System.out.println("-200: " + transform(-200));
        
    }

    // Unir los tres números transformados
    public static String rgb(int r, int g, int b) {
        return transform(r) + transform(g) + transform(b);
    }

    // Convertir el número en código
    public static String transform(int num) {
        if (num < 0) {
            return "00";
        } else if (num > 255){
            return "FF";
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 2; i++) {
            switch (num%16) {
                case 10:
                    result.append('A');
                    break;
                case 11:
                    result.append('B');
                    break;
                case 12:
                    result.append('C');
                    break;
                case 13:
                    result.append('D');
                    break;
                case 14:
                    result.append('E');
                    break;
                case 15:
                    result.append('F');
                    break;
                default:
                    result.append(num%16);
            }
            num = (num - num % 16) / 16;
        }
        return result.reverse().toString();
    }
}