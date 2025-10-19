import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        PerfilMedico paciente1 = new PerfilMedico();
        String nombres = JOptionPane.showInputDialog("Nombre: ");
        paciente1.setNombre(nombres);
        String apellidos = JOptionPane.showInputDialog("Apellido: ");
        paciente1.setApellido(apellidos);
        String sexos = JOptionPane.showInputDialog("Sexo: ");
        paciente1.setSexo(sexos);
        String dias = JOptionPane.showInputDialog("Dia(Nacimiento): ");
        paciente1.setDia(Integer.parseInt(dias));
        String meses = JOptionPane.showInputDialog("Mes(Nacimiento): ");
        paciente1.setMes(Integer.parseInt(meses));
        String años = JOptionPane.showInputDialog("Año(Nacimiento): ");
        paciente1.setAño(Integer.parseInt(años));
        String alturas = JOptionPane.showInputDialog("Altura(cm): ");
        paciente1.setAltura((double)Integer.parseInt(alturas));
        String pesos = JOptionPane.showInputDialog("Peso(kg): ");
        paciente1.setPeso(Double.parseDouble(pesos));
        paciente1.EdadFrecuencia();
        paciente1.BMI();
    }
}
