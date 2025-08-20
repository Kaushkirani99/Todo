package com.example.TodoAppModel.Model;

public class TodoAppModel
 {
     private  int id;
     private String task;
     private int status;

    public void setTask(String text) {
        this.task = text;
    }


    public void setStatus(int status) {
        this.status = status;

    }

    public String getTask(){

        return task;
    }

    public int getStatus() {
        return status;
    }

    public void setId(int Int) {
        this.id = id;
    }
    public int getId(){
        return id;
    }
}

