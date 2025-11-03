public class App {
    public static long InvertirNumero(long num){
        long invertido=0;
        int digito;
        while (num>0){
            digito=(int)num%10;
            invertido=invertido*10+digito;
            num/=10;
        }
        return invertido;
    }

    public static int ContarDigitos(long num){
        int contador=0;
        while(num>0){
            num/=10;
            contador++;
        }
        return contador;

    }


    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca un número entero positivo: ");
        long num=Long.parseLong(System.console().readLine());
        long invertido=InvertirNumero(num);
        System.out.print("Introduzca la posición a partir de la cual quiere partir el número: ");
        int pos=Integer.parseInt(System.console().readLine());
        int numPartido1=0;
        int numPartido2=0;
        int numDigitos=ContarDigitos(num);
        int pos2=numDigitos-pos;

        for (int i=1;i<pos;i++){
            int digitoInvertido=(int)invertido%10;
            numPartido1=numPartido1*10+digitoInvertido;
            invertido/=10;
        }
        
        for (int i=0;i<=numDigitos-pos;i++){
            int digito=(int)invertido%10;
            numPartido2=numPartido2*10+digito;
            invertido/=10;
        }

        System.out.printf("Los números partidos son el %d y el %d",numPartido1,numPartido2);
    }
}
