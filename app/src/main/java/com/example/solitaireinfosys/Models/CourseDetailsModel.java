package com.example.solitaireinfosys.Models;

public class CourseDetailsModel {
    private String trainer;
    private String module;
    private String duration;
    public CourseDetailsModel() {
    }

    public CourseDetailsModel(String trainer, String description, String image, String title, String duration) {
        this.trainer = trainer;
        this.module=module;
        this.duration = duration;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public String getDuration() {
        return duration;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }
}
