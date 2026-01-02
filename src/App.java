public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("¿Cúantoa números deseas introducir?");
        int cantidad = Integer.parseInt(System.console().readLine());

        int datos[] = new int[cantidad];

        for(int i = 0; i < cantidad; i++){
            System.out.print("Introduce el número " + (i + 1) + ": ");
            datos[i] = Integer.parseInt(System.console().readLine());
        }

        //Llamamos a la función
        int[] filtra = Funciones.filtra7(datos);

        //Vemos resultado
        System.out.println("Números que contienen7:");
        for(int numero : filtra){
            System.out.print(numero + " ");
        }
    }
}
