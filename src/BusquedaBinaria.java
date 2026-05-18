import models.Product;

public class BusquedaBinaria {

    public void sortByName ( Product[] products){
        for (int i = 0; i < products.length-1; i++) {
            boolean swap = false ;
            for (int j = 0; j < products.length-1-i; j++) {
                if (products[j].getNombre().equals(products[j++])){
                    Product aux = products[j];
                    products[j] = products[j+1];
                    products[j+1]= aux;
                    swap = true; 
                }
                
            }
            
        }
    }
    public int findByName(Product[] products, String nombre){
        
        int bajo = 0;
        int alto = products.length -1;
       
        // definamos bajo & alto 
        
        while (bajo <= alto){
            // definamos el punto medio
            int c = (bajo + alto)/2;
            //comparamos con la clave 
            if (products[c].getNombre().equals(nombre) ) {
                return c;
            }

            // si voy a la izq
            int comparacion = products[c].getNombre().compareTo(nombre);
            if(comparacion < 0){
                bajo = c +1;

            }else {
                alto = c -1;
            }
        
            // si es igual, retornamos el punto medio
            // si es mayor; actualizamos el index correspondiente
            // si es menor, actualizamos el index correspondiente

        }
        return -1;
        
    }
}
