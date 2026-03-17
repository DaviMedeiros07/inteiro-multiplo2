import javax.swing.JOptionPane;

public class main {

    public static void main(String[] args) {

        int numero;
        
        numero = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro número: "));
        
        if(numero % 2 == 0){
            JOptionPane.showMessageDialog(null, "O número é múltiplo de 2");
        }else{
            JOptionPane.showMessageDialog(null, "O número NÃO é múltiplo de 2");
        }
    }
}
        
