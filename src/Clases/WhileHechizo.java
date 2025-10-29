package Clases;

public class WhileHechizo {
    public  void num1(int contador)
    {

        if (contador > 5) {
            System.out.println("fin del contador");
            return;
        }

        System.out.println("Numero: " + contador);
        num1(contador + 1);
    }



    public  void num2(int suma, int num, int max) {
        if (suma > max) {
            System.out.println("la suma supero el limite con: " + suma);
            return;
        }
        int nueva = suma + num;
        System.out.println("Sumando " + num + ". Suma: " + nueva);
        num2(nueva, num + 1,max);
    }


    public static void num3(int atras) {


        if (atras < 1)
        {
            System.out.println("inicio");
            return;
        }

        System.out.println("T-" + atras);
        num3(atras - 1);
    }


    public static void num4(int i)
    {
        System.out.println("numero inicial: " + i);

        if (i % 3 == 0)
        {
            System.out.println("se pauso en " + i + " porque es un múltiplo de 3.");
            return;
        }

        num4(i + 1);
    }

    public  void num5(int actual, int parimpreso)
    {

        if (parimpreso >= 5)
        {
            System.out.println("Se imprimieron 5 numeros pares.");
            return;
        }

        System.out.println("Par: " + actual);
        num5(actual + 2, parimpreso + 1);
    }

}
