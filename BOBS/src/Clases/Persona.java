package Clases;


public class Persona
{
        String nombre;
        int edad;
        String comida;

        //debe ser igual al nombre de la clase
        // no tiene retorno ni void ni otro
        //se ejecuta una sola vez

        public Persona(String n, int e, String c)
        {
            nombre=n;
            edad=e;
            comida=c;
        }
        //Se usa cuando quieres que tus objetos tengan datos desde el inicio.
        //Tambien es util cuando un objeto ncesita preparacion inicial


    public void mostrarInfo()
    {
        System.out.println("Nombre: "+ nombre);
        System.out.println("tiene "+ edad +" anios de edad.");
        alimentacion();
    }

    public void alimentacion()
    {
        System.out.println("Le gusta comer: "+comida+".");
    }
}
