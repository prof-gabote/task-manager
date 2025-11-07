/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

/**
 *
 * @author Gabote
 */
public class Task {

    private static int count;
    private int taskId;
    private String taskName;
    private LocalDate startDateTask;
    private LocalDate endDateTask;
    private int priorityTask;
    private boolean compleatedTask;

    public Task() {
    }

    public Task(String taskName, LocalDate startDateTask, LocalDate endDateTask, int priorityTask, boolean compleatedTask) {
        this.taskId = autoIncrementId();
        this.taskName = taskName;
        this.startDateTask = startDateTask;
        this.endDateTask = endDateTask;
        this.priorityTask = priorityTask;
        this.compleatedTask = compleatedTask;
    }

    public Task(int taskId, String taskName, LocalDate startDateTask, LocalDate endDateTask, int priorityTask, boolean compleatedTask) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.startDateTask = startDateTask;
        this.endDateTask = endDateTask;
        this.priorityTask = priorityTask;
        this.compleatedTask = compleatedTask;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public LocalDate getStartDateTask() {
        return startDateTask;
    }

    public void setStartDateTask(LocalDate startDateTask) {
        this.startDateTask = startDateTask;
    }

    public LocalDate getEndDateTask() {
        return endDateTask;
    }

    public void setEndDateTask(LocalDate endDateTask) {
        this.endDateTask = endDateTask;
    }

    public int getPriorityTask() {
        return priorityTask;
    }

    public void setPriorityTask(int priorityTask) {
        this.priorityTask = priorityTask;
    }

    public boolean isCompleatedTask() {
        return compleatedTask;
    }

    public void setCompleatedTask(boolean compleatedTask) {
        this.compleatedTask = compleatedTask;
    }

    @Override
    public String toString() {
        return "Task{" + "taskId=" + taskId + ", taskName=" + taskName + ", startDateTask=" + startDateTask + ", endDateTask=" + endDateTask + ", priorityTask=" + priorityTask + ", compleatedTask=" + compleatedTask + '}';
    }
    
    public int autoIncrementId (){
        if (count <= 0) {
            count = 100;
        }
        return count++;
    }

}
