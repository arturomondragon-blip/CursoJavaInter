package generic;

public class Caja<T> {
    private T valor;
    public <M> void imprimirArray(M[] array) {
        if (array == null) {
            System.out.println("Array es null.");
            return;
        }

        for (M elemento : array) {
            System.out.println(elemento);
        }
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public T getValor() {
        return valor;
    }

    public static void main(String[] args) {
        Caja<String> caja = new Caja<>();
        caja.setValor("Juan");
        String texto = caja.getValor(); 
        System.out.println("El valor de la caja es: " + texto);
        Integer[] numeros = {1, 2, 3, 4, 5};
        caja.imprimirArray(numeros); 
    }
}
