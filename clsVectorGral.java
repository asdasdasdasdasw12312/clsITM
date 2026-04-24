public class clsVectorGral {

    // ---------------------------
    // Métodos para llenar vectores de enteros
    // ---------------------------

    public void LlenarEnteros(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = i + 1;
        }
    }

    public void LlenarEnterosPos(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = i + 1;
        }
    }

    public void LlenarEnterosPosMy0(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = i;
        }
    }

    public void LlenarEnterosNeg(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = -(i + 1);
        }
    }

    // ---------------------------
    // Métodos para llenar vectores de reales
    // ---------------------------

    public void LlenarReales(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = i + 1.0;
        }
    }

    public void LlenarRealesPos(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = i + 1.0;
        }
    }

    public void LlenarRealesPosMy0(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = i * 1.0;
        }
    }

    public void LlenarRealesNegativos(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = -(i + 1.0);
        }
    }

    // ---------------------------
    // Métodos para llenar vectores de cadenas
    // ---------------------------

    public void LlenarCadena(String[] vect) {
        for (int i = 0; i < vect.length; i++) {
            vect[i] = "T" + (i + 1);
        }
    }

    // ---------------------------
    // Métodos para mostrar vectores
    // ---------------------------

    public void mostrarEnteros(int[] vect) {
        for (int i = 0; i < vect.length; i++) {
            System.out.println(vect[i]);
        }
    }

    public void mostrarReales(double[] vect) {
        for (int i = 0; i < vect.length; i++) {
            System.out.println(vect[i]);
        }
    }

    public void mostrarCadena(String[] vect) {
        for (int i = 0; i < vect.length; i++) {
            System.out.println(vect[i]);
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