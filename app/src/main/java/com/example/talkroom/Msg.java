package com.example.talkroom;

public class Msg {
    public static final int TYPE_SENT = 1;
    public static final int TYPE_RECEIVE = 0;
    private String content;
    private String name;
    private int id;
    private  String time;

    private  int type;

//    public Msg(String content, int type) {
//        this.content = content;
//        this.type = type;
//    }

    public Msg(String content, int id, String name, String time, int type) {
        this.content = content;
        this.id = id;
        this.name = name;
        this.time = time;
        this.type = type;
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

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
