package com.example.chatcommon;

import java.io.Serializable;

public class MsgInfo implements Serializable {
    private static final long serialVersionUID = 4L;
    String time;
    String mes;
    int id;
    String name;

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MsgInfo(String time, String mes, int id, String name) {
        this.time = time;
        this.mes = mes;
        this.id = id;
        this.name = name;
    }
}
