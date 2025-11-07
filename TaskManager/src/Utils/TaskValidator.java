/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import model.Task;

/**
 *
 * @author Gabote
 */
public class TaskValidator {
    
    public static boolean valdiateTask(Task t){
        if (t == null) {
            System.out.println("Tarea es NULL.");
            return false;
        }
        if (t.getEndDateTask().isBefore(t.getStartDateTask())) {
            System.out.println("Fecha de término es antes que el inicio.");
            return false;
        }
        return true;
    }
}
