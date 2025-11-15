/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.dto;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 *
 * @author Windows
 */
public class PointDTO {

    @JsonbProperty("userID")
    private int userID;

    @JsonbProperty("classID")
    private int classID;

    @JsonbProperty("score")
    private Integer score;  // ← Integer (cho phép null)

    @JsonbProperty("note")
    private String note;

    // Constructor rỗng
    public PointDTO() {
    }

    // Constructor đầy đủ
    public PointDTO(int userID, int classID, Integer score, String note) {
        this.userID = userID;
        this.classID = classID;
        this.score = score;
        this.note = note;
    }

    // Getters & Setters
    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getClassID() {
        return classID;
    }

    public void setClassID(int classID) {
        this.classID = classID;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}