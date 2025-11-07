/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import Utils.TaskValidator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Gabote
 */
public class Project {

    private int projectId;
    private String projectName;
    private List<Task> projectTasks;

    public Project() {
    }

    public Project(int projectId, String projectName, List<Task> projectTasks) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.projectTasks = new ArrayList<>();
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public List<Task> getProjectTasks() {
        return projectTasks;
    }

    public void setProjectTasks(List<Task> projectTasks) {
        this.projectTasks = projectTasks;
    }

    public void addTaks(Task t) {
        if (!TaskValidator.valdiateTask(t)) {
            throw new RuntimeException("Error agregando tarea.");
        }

        projectTasks.add(t);
        System.out.println("Inicia la colección");
        System.out.println("Tarea " + t.getTaskId() + " agregada con éxito.");
    }

    public Task findTaskById(int id) {
        for (Task t : projectTasks) {
            if (t.getTaskId() == id) {
                return t;
            }
        }
        System.out.println("Tarea con id " + id + " no encontrada.");
        return null;
    }

    public Task findTaskByName(String name) {
        for (Task t : projectTasks) {
            if (t.getTaskName().contains(name)) {
                return t;
            }
        }
        
        System.out.println("Tarea con nombre " + name + " no encontrada.");
        return null;
    }

    public Task findByStartDate(LocalDate date) {
        for (Task t : projectTasks) {
            if (t.getStartDateTask().isEqual(date)) {
                return t;
            }
        }
        System.out.println("Tarea con fecha " + date + " no encontrada.");
        return null;
    }

    public Task updateTask(Task newTask) {
        Task old = findTaskById(newTask.getTaskId());
        
        if (old == null) {
            System.out.println("Error al actualizar.");
            return null;
        }

        old.setTaskName(newTask.getTaskName());
        old.setStartDateTask(newTask.getStartDateTask());
        old.setEndDateTask(newTask.getEndDateTask());
        old.setPriorityTask(newTask.getPriorityTask());
        old.setCompleatedTask(newTask.isCompleatedTask());

        return old;
    }

    public void deleteTaskById(int id) {
        Task toDelete = findTaskById(id);
        if (toDelete == null) {
            System.out.println("Errror al borrar.");
            return;
        }
        
        this.projectTasks.remove(toDelete);
        System.out.println("Tarea " + toDelete.getTaskId() + " borrada con éxito.");
    }

    @Override
    public String toString() {
        return "Project{" + "projectId=" + projectId + ", projectName=" + projectName + ", projectTasks=" + projectTasks + '}';
    }
}
