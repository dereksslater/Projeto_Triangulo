

import javax.swing.JOptionPane;


public class Main {

    public static void main(String[] args) {
        double base, altura , area;
        base = Double.parseDouble(JOptionPane.showInputDialog("digite a base"));
        altura = Double.parseDouble(JOptionPane.showInputDialog("digite a altura"));
        area = (base * altura)/2.0;
        JOptionPane.showMessageDialog(null, "A area é " + area);
        
        
    }
}
