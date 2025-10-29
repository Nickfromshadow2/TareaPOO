package Clases;

public class EjercicioWhileHechizo
{
    WhileHechizo whileHechizo = new WhileHechizo();

    public void num1(int aumento)
    {
        System.out.println("Contador Recursivo");
        whileHechizo.num1(aumento);
    }

    public void num2(int suma, int num, int max){
        System.out.println("Suma recursiva");
        whileHechizo.num2(suma, num, max);
    }

    public void num3(int cuentaAtras)
    {
        System.out.println("Contador");
        whileHechizo.num3(cuentaAtras);
    }

    public void num4(int i)
    {
        System.out.println("pausa multiplo x3");
        whileHechizo.num4(i);
    }

    public void num5(int actual, int impreso)
    {
        System.out.println("Impresion de Pares");
        whileHechizo.num5(actual, impreso);
    }
}
