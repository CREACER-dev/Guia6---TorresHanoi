package common;

public class validar {
    
    public validar() {
        throw new UnsupportedOperationException("la clase \"validar\" es utilitaria, no se puede instanciar");
    }

    public static boolean valorEnIntervalo(int limInferior, int limSuperior, int dato) {
        return (dato >= limInferior || dato <= limSuperior);
    }

    public static boolean siValorEsEntero(String dato) {
        try {
            Integer.valueOf(dato);
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }
}
