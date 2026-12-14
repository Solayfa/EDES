public class Utilidades {
    public static int sumar(int a, int b) {
        return a + b;
    }

    public static double sumarDecimales(double a, double b) {
        return a + b;
    }

    public static double promedio(double a, double b) {
        return (a + b) / 2;
    }

    public static double areaCirculo(double radio) {
        return Math.PI * radio * radio;
    }

    public static boolean esMayorDeEdad(int edad) {
        return edad >= 18;
    }

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static String nombreDelDia(int numero) {
        switch (numero) {
            case 1:
                return "lunes";
            case 2:
                return "martes";
            case 3:
                return "miércoles";
            case 4:
                return "jueves";
            case 5:
                return "viernes";
            case 6:
                return "sábado";
            case 7:
                return "domingo";
            default:
                return null;
        }
    }

    public static int contarVocales(String texto) {
        int contador = 0;
        for (char c : texto.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                contador++;
            }
        }
        return contador;
    }

    public static int[] dobles(int[] numeros) {

        int[] resultado = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            resultado[i] = numeros[i] * 2;
        }
        return resultado;
    }

    public static double raizCuadrada(double numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("No existe la raíz de un número negativo");
        }
        return Math.sqrt(numero);
    }

    // Ejercicio 9: este método tiene un error a propósito
    public static boolean esBisiesto(int anio) {
        return anio % 4 == 0;
    }

    public static String calificacion(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota fuera de rango");
        }
        if (nota < 5)
            return "Suspenso";
        if (nota < 7)
            return "Aprobado";
        if (nota < 9)
            return "Notable";
        return "Sobresaliente";
    }
}