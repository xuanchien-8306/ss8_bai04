package com.bai4.entity;

import jakarta.persistence.*;

@Entity
public class LessonVideo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long courseId;

    private String videoUrl;

    private Boolean isFree;

    public LessonVideo() {
    }

    public LessonVideo(Long id, Long courseId, String videoUrl, Boolean isFree) {
        this.id = id;
        this.courseId = courseId;
        this.videoUrl = videoUrl;
        this.isFree = isFree;
    }

    public Long getId() {
        return id;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public Boolean getIsFree() {
        return isFree;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public void setIsFree(Boolean free) {
        isFree = free;
    }
}
