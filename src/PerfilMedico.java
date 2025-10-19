import java.awt.Component;
import java.text.DecimalFormat;
import javax.swing.JOptionPane;

public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int dia;
    private int mes;
    private int año;
    private double altura;
    private double peso;
    DecimalFormat df = new DecimalFormat("#.00");

    public PerfilMedico() {
    }

    public PerfilMedico(String nombre, String apellido, String sexo, int dia, int mes, int año, double altura, double peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.dia = dia;
        this.mes = mes;
        this.año = año;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getSexo() {
        return this.sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getDia() {
        return this.dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return this.mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAño() {
        return this.año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public double getAltura() {
        return this.altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return this.peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void EdadFrecuencia() {
        int edad = 2025 - this.año;
        String resultado = "La edad del paciente " + this.nombre + " es " + edad;
        int fcardiaca = 220 - edad;
        String frecuenciacardiaca = "la frecuencia cardiaca mxima del paciente " + this.nombre + " es " + fcardiaca + " por minuto";
        double fcesperada = (double)fcardiaca * 0.65;
        String fcardiacaesperada = "La frecuencia cardiaca esperada es de " + fcesperada + " por minuto";
        JOptionPane.showMessageDialog((Component)null, resultado + "\n" + frecuenciacardiaca + "\n" + fcardiacaesperada);
    }

    public void BMI() {
        double bmi = this.peso / Math.pow(this.altura / (double)100.0F, (double)2.0F);
        String var10000 = this.df.format(bmi);
        String indicemasacorporal = "El BMI del paciente 1 es de " + var10000;
        JOptionPane.showMessageDialog((Component)null, indicemasacorporal);
        JOptionPane.showMessageDialog((Component)null, "VALORES DE BMI\nBajo peso: menos de 18.5\nNormal: entre 18.5 y 24.9\nSobrepeso: entre 25 y 29.9\nObeso: 30 o más ");
        if (bmi < (double)18.5F) {
            JOptionPane.showMessageDialog((Component)null, "SE ENCUENTRA EN BAJO PESO");
        }

        if (bmi >= (double)18.5F && bmi <= 24.9) {
            JOptionPane.showMessageDialog((Component)null, "SE ENCUENTRA  EN UN PESO NORMAL");
        }

        if (bmi >= (double)25.0F && bmi <= 29.9) {
            JOptionPane.showMessageDialog((Component)null, "SE ENCUENTRA  EN SOBREPESO");
        }

        if (bmi >= (double)30.0F) {
            JOptionPane.showMessageDialog((Component)null, "SE ENCUENTRA  EN OBESIDAD");
        }

    }
}