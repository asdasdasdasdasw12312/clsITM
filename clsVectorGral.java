public class clsVectorGral {

    static clsGenerales cls = new clsGenerales(); // Para pedir datos al usuario

    // ---------------------------
    // Métodos para llenar vectores de enteros
    // ---------------------------

    public int[] LlenarEnteros(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerEntero("Ingrese el entero #" + (i + 1));
        }
        return vect;
    }

    public int[] LlenarEnterosPos(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerEnteroPos("Ingrese el entero positivo #" + (i + 1));
        }
        return vect;
    }

    public int[] LlenarEnterosPosMy0(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerEnteroPosMy0("Ingrese el entero mayor a 0 #" + (i + 1));
        }
        return vect;
    }

    public int[] LlenarEnterosNeg(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerEnteroNeg("Ingrese el entero negativo #" + (i + 1));
        }
        return vect;
    }

    // ---------------------------
    // Métodos para llenar vectores de reales
    // ---------------------------

    public double[] LlenarReales(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerReal_f("Ingrese el número real #" + (i + 1));
        }
        return vect;
    }

    public double[] LlenarRealesPos(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerRealPos_f("Ingrese el número real positivo #" + (i + 1));
        }
        return vect;
    }

    public double[] LlenarRealesPosMy0(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerRealPosMy0_f("Ingrese el número real mayor a 0 #" + (i + 1));
        }
        return vect;
    }

    public double[] LlenarRealesNegativos(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerRealNeg_f("Ingrese el número real negativo #" + (i + 1));
        }
        return vect;
    }

    // ---------------------------
    // Métodos para llenar vectores de cadenas
    // ---------------------------

    public String[] LlenarCadena(String[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = cls.leerCadena2("Ingrese la cadena #" + (i + 1));
        }
        return vect;
    }

    // ---------------------------
    // Métodos para mostrar vectores
    // ---------------------------

    public void mostrarEnteros(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            System.out.println("Pos " + i + ": " + vect[i]);
        }
    }

    public void mostrarReales(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            System.out.println("Pos " + i + ": " + vect[i]);
        }
    }

    public void mostrarCadena(String[] vect) {
        for (int i = 0; i < vect.length; i++) {
            System.out.println("Pos " + i + ": " + vect[i]);
        }
    }

    // ---------------------------
    // Métodos para sumar vectores
    // ---------------------------

    public int sumarEnteros(int[] vect) {
        int suma = 0;
        for (int i = 0; i < vect.length; i++) {
            suma += vect[i];
        }
        return suma;
    }

    public double sumarReales(double[] vect) {
        double suma = 0;
        for (int i = 0; i < vect.length; i++) {
            suma += vect[i];
        }
        return suma;
    }
}