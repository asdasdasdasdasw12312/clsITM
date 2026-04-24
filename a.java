public class a {
    static clsGenerales cls = new clsGenerales();
    static clsVectorGral vec = new clsVectorGral();

    public static void main(String[] args) {
        int tamaño = cls.leerEnteroPosMy0("Ingrese el tamaño de numeros a leer");
        double numeros[] = new double[tamaño];
        double mostrar[] = new double[4];
        numeros = vec.LlenarRealesNegativos(numeros);
        mostrar = mostrarMenorYMayor(numeros);
        double suma = vec.sumarReales(numeros);
        System.out.println("Ingrese a que indice le quiere sacar el cuadrado (0-n");
        double promedio = vec.sumarReales(numeros) / numeros.length;
        cls.Mensaje("El numero mayor es:  " + mostrar[0] + " \n esta en la posicion: " + mostrar[1] + " \n El numero menor es: " + mostrar[2] + " \n esta en la posicion: " + mostrar[3] + "\n  la suma es: " + suma + " \n el promedio es: " + promedio + " \n el indice al cuadrado es: " + sacarCuadrado(numeros));
        
    }
    public static double[] llenarVector(double[] numeros){
        return vec.LlenarRealesNegativos(numeros);

    }
    public static double sacarCuadrado(double[] numeros){
        int indice = cls.leerEnteroPos("Ingrese el indice para sacarle el cuadrado");
        return Math.pow(numeros[indice], 2);

    }
    public static double[] mostrarMenorYMayor(double[] numeros){
        double mayor=numeros[0], menor=numeros[0];
        int pos1=0, pos2=0;
        for (int i = 1; i < numeros.length; i++) {
            if(numeros[i] > mayor){
                mayor = numeros[i];
                pos1 = i; 
            }
            if(numeros[i] <= menor){
                menor = numeros[i];
                pos2 = i;
            }
        }
        double numero[] = new double[4];
        numero[0] = mayor;
        numero[1] = pos1;
        numero[2] = menor;
        numero[3] = pos2;
        return numero;
    }
    
}
