import java.util.Arrays;

public class SelectionSort {

    public void soirt(int[] arr){
        int n= arr.length;
        int minIndex;
        
        for (int i = 0; i < n-1; i++) { //recorremos el arreglo evitando el desbordamiento 
            minIndex=i; //suponemos que el minimo 
            for (int j = i+1; j < n; j++){
                if(arr[j]<arr[minIndex]){
                    minIndex=j; //seleccionamos al indice del elemento menor
                }
            }
            int temp=arr[minIndex]; //guardamos el valor del minimo
            arr[minIndex]=arr[i]; //intercambiamo mandamos el valor del actual a la posicion del 
            arr[i]=temp; //en la posicion actual guardamos el temporal
        }
        System.err.println("Arreglo ordenado");
        System.out.println(Arrays.toString(arr));
    }
}
