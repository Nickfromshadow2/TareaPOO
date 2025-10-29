package Clases;

import java.util.Scanner;

public class CicloWhile
{
    static public  void Mientras(String args[])
    {
        int inicio;
        int fin;
        int mientras;

        public CicloWhile(int in, int fi, int mi)
        {
            this.rangoInicio = in;
            this.rangoFin = fi;
            this.incremento = mi;

        }

        public void whileHechizo()
        {
            if(fin<=inicio)
            {
                System.out.println("fin");
                return;
            }


            System.out.println(inicio);
            inicio+=mientras;
            whileHechizo();
        }
    }
}
