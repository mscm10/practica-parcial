public class practico3 {
    public static void main(String[] args) {
        int n = 50;// cantidad de numeros en la secuencia

        long a = 0, b = 1;// usamos long porque los numeros crecen rapido

        System.out.println(a + " " + b);
        
        for (int i = 2; i < n; i++) {
            long siguiente = a + b; // siguiente numero en la secuencia
            System.out.print("," + siguiente);
       
       
           a = b;
           b = siguiente;
            
        }
    }

}
