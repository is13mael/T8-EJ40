public class Funciones {
    public static int[] filtra7(int x[]){
        int contador = 0;

        //Contar cuántos números contienen 7
        for(int numero : x){
            if (String.valueOf(numero).contains("7")) {
                contador++;
            }
        }

        //Si no hay ninguno hacemos lo siguiente:
        if (contador == 0) {
            return new int[]{-1};
        }

        //Crea array resultado 
        int[] resultado = new int[contador];
        int i = 0;

        for(int numero : x){
            if (String.valueOf(numero).contains("7")) {
                resultado[i++]= numero;
            }
        }
        return resultado;
    }
}
