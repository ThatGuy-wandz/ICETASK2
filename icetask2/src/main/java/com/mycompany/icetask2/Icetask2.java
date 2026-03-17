/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask2;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class Icetask2 {

    public static void main(String[] args) {
        int response =JOptionPane.showConfirmDialog(null,
                "A data input error has occured. Continue?",
                 "Data input error",JOptionPane.YES_NO_OPTION,JOptionPane.ERROR_MESSAGE);
    }
}
