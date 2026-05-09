package com.example.solitaireinfosys.Models;

public class notificationDetailsModel {
    private String trainer;
    private String messageTitle;
    private String date;
    private String MsgType;
    private String module;

    public notificationDetailsModel() {
    }
    public notificationDetailsModel(String trainer, String messageTitle, String date, String msgType, String module) {
        this.trainer = trainer;
        this.messageTitle = messageTitle;
        this.date = date;
        this.MsgType = msgType;
        this.module = module;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public String getMessageTitle() {
        return messageTitle;
    }

    public void setMessageTitle(String messageTitle) {
        this.messageTitle = messageTitle;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMsgType() {
        return MsgType;
    }

    public void setMsgType(String msgType) {
        MsgType = msgType;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }
}
