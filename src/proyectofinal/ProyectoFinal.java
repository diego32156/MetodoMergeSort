package proyectofinal;

import java.util.Arrays;


public class ProyectoFinal {
	
//	static String[] inputArray = {"DE 47894","LA 29635","Y 27362","EL 25628","QUE 24080","EN 23115", "LOS 19429" , "4","5","3","2","10"};
	static int i,j,l,m,r, n1 ,n2;
static void insertionSort (String[] inputArray, int i, int j){
		String key;
		System.out.println(Arrays.toString(inputArray));
			  for (j = 1; j < inputArray.length; j++) { //the condition has changed
			    key = inputArray[j];
			    i = j - 1;
			    while (i >= 0) {
			      if (key.compareTo(inputArray[i]) > 0) {//here too
			        break;
			      }
			      inputArray[i + 1] = inputArray[i];
			      i--;
			    }
			    inputArray[i + 1] = key;
//			    System.out.println(Arrays.toString(inputArray));

			  }
}
static void sort(String[] inputArray, int l, int m) {

		if (l < r) {
			// Encuentra el punto medio del vector.
			 m = (l + r) / 2;

			// Divide la primera y segunda mitad (llamada recursiva).
			sort(inputArray, l, m);
			sort(inputArray, m + 1, r);

			// Une las mitades.
			merge(inputArray, l, m, r);

		}
}

static void merge(String[] inputArray, int left, int middle, int right) {

		//Encuentra el tamaño de los sub-vectores para unirlos.
	   n1 = middle - left + 1;
	   n2 = right - middle;

	  //Vectores temporales.
	  String  l[] = new String [n1];
	  String  r[] = new String [n2];

	  //Copia los datos a los arrays temporales.
	  for (int i=0; i < n1; i++) {
	    l[i] = inputArray[ left + i];
	  }
	  for (int j=0; i < n2; j++) {
	    r[j] = inputArray[m + j + 1];
	  }
	  /* Une los vectorestemporales. */

	  //Índices inicial del primer y segundo sub-vector.
	  int i = 0, j = 0;

	  //Índice inicial del sub-vector arr[].
	  int k = left;

	  //Ordenamiento.
	  while (i < n1 && j < n2) {
	    if (l[i].compareTo(r[j]) < 0) {
	    	inputArray[k] = l[i];
	    	
	      i++;
	    } else {
	    	inputArray[k] = r[j];
	        j++;
	    }
	    k++;
	  }//Fin del while.

	  /* Si quedan elementos por ordenar */
	  //Copiar los elementos restantes de leftArray[].
	  while (i < n1) {
		  inputArray[k] = l[i];
	    i++;
	    k++;
	  }
	  //Copiar los elementos restantes de rightArray[].
	  while (j < n2) {
		  inputArray[k] = r[j];
	    j++;
	    k++;
	 
	  }
	}

public static void main(String[] args) {
	
	ProyectoFinal mergeSort = new ProyectoFinal();
	String[] inputArray = {"DE 47894","LA 29635","Y 27362","EL 25628","QUE 24080","EN 23115", "LOS 19429" , "A 21","W 65","T 80","G 55","Z 99"};
	
//		int arr[] = { 5, 26, 12, 6, 1, 4, 7 };
		int n = inputArray.length;

   

    System.out.println("Array original:");
    for (String value : inputArray) {
        System.out.print(value + " ");
    }

    System.out.println();

    System.out.println("Array ordenado:");
    mergeSort.sort(inputArray,0,n-1);
    mergeSort.insertionSort(inputArray,0,n-1);
    System.out.println(Arrays.toString(inputArray));
    
   
}





}