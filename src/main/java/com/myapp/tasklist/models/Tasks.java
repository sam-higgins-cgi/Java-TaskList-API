package com.myapp.tasklist.models;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Tasks {

    /* Column Names  */
    public static final String
        ID = "id",
        TITLE = "task_title",
        IS_DONE = "is_done",
        DATE_ADDED = "date_added",
        DATE_DONE = "date_done";

    /* Field Definitions */
    @JsonProperty(ID)
    private int _id;

    public int id() { return _id; }
    public void setId(int id) { this._id = id; }

    @JsonProperty(TITLE)
    private String _title;

    public String title() { return _title; }
    public void setTitle(String title) { this._title = title; }

    @JsonProperty(IS_DONE)
    private boolean _isDone;

    public boolean isDone() { return _isDone; }
    public void setIsDone(boolean isDone) { this._isDone = isDone; }
    
    @JsonProperty(DATE_ADDED)
    private Timestamp _dateAdded;

    public Timestamp dateAdded() { return _dateAdded; }
    public void setDateAdded(Timestamp dateAdded) { this._dateAdded = dateAdded; }
    
    @JsonProperty(DATE_DONE)
    private Timestamp _dateDone;

    public Timestamp dateDone() { return _dateDone; }
    public void setDateDone(Timestamp dateDone) { this._dateDone = dateDone; }

    /* Constructors */
    public Tasks(int id, String title, boolean isDone, Timestamp dateAdded, Timestamp dateDone) {
        setId(id);
        setTitle(title);
        setIsDone(isDone);
        setDateAdded(dateAdded);
        setDateDone(dateDone);
    }

    public Tasks(String taskTitle) {
        this(-1, taskTitle, false, null, null);
    }

    public Tasks(int id) {
        this(id, null, false, null, null);
    }

    public Tasks() {

    }
}