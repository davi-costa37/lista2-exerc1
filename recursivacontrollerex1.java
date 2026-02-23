package lista2rec;

public class recursivacontrollerex1 {

    public int multiplicar(int A, int B) {

        // Caso base
        if (B == 0) {
            return 0;
        }

        // Se B for negativo
        if (B < 0) {
            return -multiplicar(A, -B);
        }

        // Chamada recursiva (soma sucessiva)
        return A + multiplicar(A, B - 1);
    }
}