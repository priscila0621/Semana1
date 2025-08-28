package run;

import models.Student;

import javax.swing.*;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Sesión 2, Miércoles 27 de agosto");
        //Variables primitivas
        int numero = 0;
        int Numero = 1;
        int numerO = 3;
        System.out.println(""+numero);
        System.out.println(""+Numero);
        System.out.println(""+numerO);
        float salario = 2500.00f;
        System.out.println(""+salario);
        String carrera = "Ingeniería en Sistemas de la Información";
        JOptionPane.showMessageDialog(null,carrera);

        Student student = new Student("José", "Durán", "Administración", 100);
        JOptionPane.showMessageDialog(null,student);

    }

}
