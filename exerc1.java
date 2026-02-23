package lista2rec;

import javax.swing.JOptionPane;

public class exerc1 {

    public static void main(String[] args) {

        int A = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de A:"));
        int B = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de B:"));

        recursivacontrollerex1 controller = new recursivacontrollerex1();

        int resultado = controller.multiplicar(A, B);

        JOptionPane.showMessageDialog(null, 
                "Resultado da multiplicação: " + resultado);
    }
}