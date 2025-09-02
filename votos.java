import java.util.Scanner;
public class votos{
    public static void main(String[]args){
        Scanner enter = new Scanner(System.in);
        String nombreUsuario1;
        int cantidad;
        String nombreUsuario2;
        String identificacion;

            System.out.println("ingrese su nombre porfavor");
            nombreUsuario1=enter.nextLine();

             System.out.println("gracias"+" "+nombreUsuario1);
             System.out.println("porfavor, ingrese la cantidad de personas a entrevistar");
             cantidad=enter.nextInt();

                 for (int i =0;i< cantidad;i++){
                 System.out.println("ingrese el nombre del usuario"+" "+(i+1));
                 nombreUsuario2=enter.next();
                 }
                 for (int i =0;i< cantidad;i++){
                 System.out.println("ingrese el numero de DPI del usuario "+" "+(i+1)+" "+"(12 digitos)");
                 identificacion=enter.next();
                
                 
    }
}
}