package Clases;

public class ForHechizo
{
    public ForHechizo() {
    }

    public void Ejercicio1(int var1, int var2) {
        System.out.println(var2);
        if (var2 < var1) {
            this.Ejercicio1(var1, var2 + 1);
        }
    }

    public void Ejercicio2(int var1, int var2) {
        if (var1 == 0) {
            System.out.println(var2);
        } else {
            this.Ejercicio2(var1 - 1, var2 + var1);
        }
    }

    public void Ejercicio3(int var1, int var2) {
        if (var2 <= 10) {
            System.out.println("" + var2 + " x " + var1 + " = " + var2 * var1);
            this.Ejercicio3(var1, var2 + 1);
        }
    }

    public void Ejercicio4(int var1, int var2) {
        if (var1 <= var2) {
            System.out.println(var1 * 2);
            this.Ejercicio4(var1 + 1, var2);
        }
    }

    public void Ejercicio5(int var1, long var2, int var4) {
        if (var1 == 0) {
            System.out.println("El factorial de " + var4 + " es: " + var2);
        } else {
            this.Ejercicio5(var1 - 1, var2 * (long)var1, var4);
        }
    }
}
