package Clases;

public class EjercicioForHechizo
{
    ForHechizo forHechizo = new ForHechizo();


    public void num1(int lim, int start)
    {
        System.out.println("Numeros del 1 al 100:");
        forHechizo.num1(lim, start);
    }

    public void num2(int n, int acumulador)
    {
        System.out.println("Suma de los numeros del 1 al 50:");
        forHechizo.num2(n, acumulador);
    }

    public void num3(int numeroInicial, int i)
    {
        System.out.println("Tabla de multiplicar del "+numeroInicial+":");
        forHechizo.num3(numeroInicial, i);
    }


    public void num4(int i, int lim)
    {
        System.out.println("Multiplica los numeros del 1 al 50 y imprime el resultado:");
        forHechizo.num4(i, lim);
    }

    public void num5(int n, long resultado, int original)
    {
        System.out.println("El factorial del numero ingresado:");
        forHechizo.num5(n, resultado, original);
    }
}
