package ejerciciorefactorisado.compartido;

public final class Errores {
    private Errores() {}

    public static class SinStockSuficiente extends RuntimeException {
        public SinStockSuficiente(String id, int solicitado, int disponible) {
            super("No hay stock suficiente para '" + id + "' (solicitado: " + solicitado + ", disponible: " + disponible + ")");
        }
    }
    public static class ArgumentoInvalido extends IllegalArgumentException {
        public ArgumentoInvalido(String mensaje) { super(mensaje); }
    }
    public static class NoEncontrado extends RuntimeException {
        public NoEncontrado(String mensaje) { super(mensaje); }
    }
}
