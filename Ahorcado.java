import java.util.Scanner;

public class Ahorcado
{
    public static void main(String[] args) 
    {
      Scanner sc = new Scanner(System.in);
      int vidas = 6;
      boolean ganado = false;
      String[] palabrapredefinida = {"barco", "fotos", "ordenador", "manzana", "amarillo"};
      
      System.out.print("¿Quieres introducir tú la palabra? Escribe si o no: ");
      String opcion = sc.nextLine();

String palabrasecreta;

if (opcion.equals("si"))
{
    System.out.println("Introduce la palabra a adivinar: ");
    palabrasecreta = sc.nextLine();
}
else if (opcion.equals("no"))
{
    int aleatorio = (int) (Math.random() * palabrapredefinida.length);
    palabrasecreta = palabrapredefinida[aleatorio];
    System.out.println("Se ha elegido una palabra de forma aleatoria.");
}
else
{
    System.out.println("Respuesta no válida.");
    sc.close();
    return;
}
      char[] arraysecreto = palabrasecreta.toCharArray();
      char[] rayas = new char[palabrasecreta.length()];

      for (int i = 0; i < rayas.length; i++)
      {
        rayas[i] = '_'; 
      }
        
      while (vidas > 0 && !ganado)
      {
        for (int i = 0; i < rayas.length; i++) {
            System.out.print(rayas[i] + " ");
        }
      
        System.out.print("Te quedan " + vidas + " vidas.");

        System.out.print(" Escribe una letra: ");
        String letra = sc.nextLine();
        
        char letrachar = letra.charAt(0);
        boolean acierto = false;
        
        for (int i = 0; i < arraysecreto.length; i++) {
            if (arraysecreto[i] == letrachar) 
            {
                rayas[i] = letrachar; 
                acierto = true;
            }
        }        

        if(!acierto)
        {
          vidas--;
          System.out.print("Esta letra no está en la palabra.");
        }
        else
        {
          System.out.print("¡Acertaste!"); 
        }
           
        if (String.valueOf(rayas).equals(palabrasecreta))
        {
            ganado = true;
        }

        System.out.println();
      }
      
      if (ganado)
      {
        System.out.println("Has ganado!");
      } 
      else
      {
        System.out.println("Has perdido.");
      }
        
      sc.close();
    }
}