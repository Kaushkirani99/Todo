package com.example.TodoAppModel.Model;

public class todoModel {
    private String task;
    private int id,status;


    public int getStatus() {
        return status;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public todoModel(int id, String task, int status){
        this.id =id;
        this.task =task;
        this.status=status;
    }
}
