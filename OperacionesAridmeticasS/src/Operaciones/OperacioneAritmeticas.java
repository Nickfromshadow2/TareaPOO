package Operaciones;

public class OperacioneAritmeticas
{
    int suma=10;
    int resta=5;
    float multiplicacion=15;
    double division=5;



    public OperacioneAritmeticas(int s, int r, float m, double d)
    {
        suma=s;
        resta=r;
        multiplicacion=m;
        division=d;
        mostrarInfo();
    }

    public void mostrarInfo()
    {
        System.out.println("La suma es: "+suma);
        System.out.println("La resta es: "+resta);
        System.out.println("La multiplicacion es: "+multiplicacion);
        System.out.println("La division es: "+division);
    }
}
