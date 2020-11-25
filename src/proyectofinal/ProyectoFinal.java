package proyectofinal;

import java.util.Arrays;
import java.util.Collections;

public class ProyectoFinal {
	
	   void merge(int[] arr, int l, int m, int r)
	    {
	        // Find sizes of two subarrays to be merged
	        int n1 = m - l + 1;
	        int n2 = r - m;
	 
	        /* Create temp arrays */
	        int L[] = new int[n1];
	        int R[] = new int[n2];
	 
	        /*Copy data to temp arrays*/
	        for (int i = 0; i < n1; ++i)
	            L[i] = arr[l + i];
	        for (int j = 0; j < n2; ++j)
	            R[j] = arr[m + 1 + j];
	 
	        /* Merge the temp arrays */
	 
	        // Initial indexes of first and second subarrays
	        int i = 0, j = 0;
	 
	        // Initial index of merged subarry array
	        int k = l;
	        while (i < n1 && j < n2) 
	        {
	            if (L[i] <= R[j]) 
	            {
	                arr[k] = L[i];
	                i++;
	            }

	            else 
	            {
	                arr[k] = R[j];
	                j++;
	            }
	            k++;
	        }
	 
	        /* Copy remaining elements of L[] if any */
	        while (i < n1) 
	        {
	            arr[k] = L[i];
	            i++;
	            k++;
	        }
	 
	        /* Copy remaining elements of R[] if any */
	        while (j < n2) 
	        {
	            arr[k] = R[j];
	            j++;
	            k++;
	        }
	    }
	 
	    // Main function that sorts arr[l..r] using
	    // merge()
	    void sort(int[] arr, int l, int r)
	    {
	        if (l < r) 
	        {
	            // Find the middle point
	            int m = (l + r) / 2;
	 
	            // Sort first and second halves
	            sort(arr, l, m);
	            sort(arr, m + 1, r);
	 
	            // Merge the sorted halves
	            merge(arr, l, m, r);
	        }
	    }
	    
	    
	    
	    void insertionSort(int arr[]) {  
	        int n = arr.length;  
	        for (int j = 1; j < n; j++) {  
	        	int key = arr[j];  
	            int i = j-1;  
	            while ( (i > -1) && ( arr [i] > key ) ) {  
	                arr [i+1] = arr [i];  
	                i--;  
	            }  
	            arr[i+1] = key;  
	        }  
	    } 
	 
	    /* A utility function to print array of size n */
	    static void printArray(int[] arr)
	    {
	        int n = arr.length;
	        for (int i = 0; i < n; ++i)
	            System.out.print(arr[i] + " ");
	        System.out.println();
	    }
	 
	    // Driver method
	    public static void main(int args[])
	    {
	    	int [] arr = new int[]{45, 23, 21, 4,76, 12, 1,9, 10, 10000};
	 
	    	/*for (int i = 0; i < arr.length; i++) {
	    	    arr[i] = i;
	    	}*/
	    	
	    	Collections.shuffle(Arrays.asList(arr));
	    	
	        System.out.println("Given Array");
	        printArray(arr);
	 
	        //long startTime = System.nanoTime();
	        //long endTime = System.nanoTime();
	        ProyectoFinal ob = new ProyectoFinal();
	        ob.sort(arr, 0, arr.length - 1);
	 
	        System.out.println("\nSorted array");
	        printArray(arr);
	        
	        System.out.println(realizarBusqueda(arr, 12));
	        
	        //System.out.println("Merge Sort runtime: " + (endTime - startTime));
	    }
	    
	    public static String realizarBusqueda(int[] arr, int datoBuscar) 
	    {
	        String resultado = "";
	        int tamaño = arr.length;
	        int mitad = tamaño / 2;
	        
	        if(arr[mitad] == datoBuscar) 
	        {
	            resultado = "El dato: " + datoBuscar + " existe en el arreglo.";
	        }
	        
	        else if(tamaño == 1) 
	        {
	            resultado = "El dato que desea buscar no se encuentra en el arreglo";
	        }
	        
	        else if(arr[mitad] > datoBuscar) 
	        {
	            return realizarBusqueda(Arrays.copyOfRange(arr, 0, mitad), datoBuscar);
	        }
	        
	        else 
	        {
	            return realizarBusqueda(Arrays.copyOfRange(arr, mitad+1, tamaño), datoBuscar);
	        }
	        
	        return resultado;
	    }

}
